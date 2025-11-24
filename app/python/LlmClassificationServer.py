import sys
import torch
import threading
import time
from transformers import AutoModelForCausalLM, AutoTokenizer
from peft import PeftModel
from flask import Flask, request, jsonify
import re
from typing import Dict, Any
import os

# --- Configuration ---
os.environ["PYTORCH_CUDA_ALLOC_CONF"] = "expandable_segments:True"

MODEL_NAME = "eryk-mazus/polka-1.1b"
ADAPTER_PATH = "model/checkpoint-1395"
DEVICE = "cuda" if torch.cuda.is_available() else "cpu"

# --- Global variables ---
model = None
tokenizer = None
model_ready = False
app = Flask(__name__)
# --------------------

PROMPT_TEMPLATE = "Dla zgłoszenia: {call}, dodaj do każdego linijke result w takiej postaci: Liczba_poszkodowanych, [typ_zdarzenia (może być lista, czyli kilka)]"

def load_model_and_tokenizer():
    """
    Loads the model and tokenizer from the Hugging Face Hub into memory.
    """
    global model, tokenizer, model_ready
    try:
        print(f"Loading base model '{MODEL_NAME}'...")
        base_model = AutoModelForCausalLM.from_pretrained(MODEL_NAME, device_map="auto", torch_dtype=torch.float16, force_download=True)
        
        print(f"Loading adapter '{ADAPTER_PATH}'...")
        model = PeftModel.from_pretrained(base_model, ADAPTER_PATH)
        
        print("Merging adapter with the base model...")
        model = model.merge_and_unload()

        tokenizer = AutoTokenizer.from_pretrained(MODEL_NAME, force_download=True)
        tokenizer.pad_token = tokenizer.eos_token

        model.eval()
        model_ready = True
        print("Model with adapter loaded successfully. Server is ready.", file=sys.stderr)
    except Exception as e:
        print(f"Error during model loading: {e}", file=sys.stderr)
        sys.exit(1)

loading_thread = threading.Thread(target=load_model_and_tokenizer)
loading_thread.start()

def run_inference(full_prompt: str) -> str:
    """
    Runs inference on the loaded model with the given prompt.
    """
    try:
        inputs = tokenizer(full_prompt, return_tensors="pt").to(DEVICE)

        with torch.no_grad():
            outputs = model.generate(
                **inputs,
                do_sample=True,
                temperature=0.7,
                top_k=50,
                top_p=0.95,
                min_new_tokens=5,
                max_new_tokens=120,
                num_return_sequences=1
            )

        # Decode only the newly generated tokens
        generated_tokens = outputs[0][inputs["input_ids"].shape[1]:]
        generated_text = tokenizer.decode(generated_tokens, skip_special_tokens=True).strip()

        return generated_text

    except Exception as e:
        print(f"Error during inference: {e}", file=sys.stderr)
        return "Invalid generation"

def parse_result_line(result_text: str) -> Dict[str, Any]:
    """
    Parses the raw model output string into a structured dictionary.
    """
    # Find the first occurrence of "Result:" and take the text after it.
    if "Result:" in result_text:
        result_text = result_text.split("Result:", 1)[1].strip()

    injuries_str = "0"
    types = []

    # Split by the first comma to separate injuries from event types
    parts = result_text.split(';', 1)

    injuries_str = parts[0]

    if len(parts) > 1:
        # Find the content within the square brackets
        types_raw = parts[1].strip()
        types_match = re.search(r"\[([^]]+)]", types_raw)
        if types_match:
            # Split the types by comma and clean them up
            raw_types = types_match.group(1).split(',')
            types = [t.strip().lower().replace("'", "").replace('"', '') for t in raw_types if t.strip()]

    return {
        "injuries": injuries_str,
        "event_types": types
    }

@app.route('/health', methods=['GET'])
def health_check():
    if not model_ready:
        return jsonify({"status": "loading"}), 503
    return jsonify({"status": "ready"}), 200

@app.route('/classify_description', methods=['POST'])
def classify_description():
    """
    Flask endpoint to classify a list of description.
    """

    if not model_ready:
        return jsonify({"error": "Model is still loading"}), 503

    data = request.get_json()
    if not data or 'entries' not in data or not isinstance(data['entries'], list):
        return jsonify({"error": "Request must be a JSON object with an 'entries' list."}), 400

    entries = data['entries']
    classified_results = []

    for entry in entries:
        # Fix input to work with current model, to change later
        entry = "Dane zgłaszającego: Empty\n Lokalizacja: Empty\n Opis: " + entry

        full_prompt = PROMPT_TEMPLATE.format(call=entry)
        generated_output = run_inference(full_prompt)

        if generated_output == "Invalid generation":
            result_data = {"injuries": "0", "event_types": ["system_error"]}
        else:
            # Extract Result line, to change in the future, model should only take description and return result
            result = generated_output.split('\n')[3]
            print(result)
            result_data = parse_result_line(result)

        classified_results.append({
            "original_call": entry,
            "injuries": result_data["injuries"],
            "event_types": result_data["event_types"]
        })

    return jsonify(classified_results)

if __name__ == '__main__':
    print("Starting Flask Server immediately...", file=sys.stderr)
    app.run(host='0.0.0.0', port=5000, debug=False)
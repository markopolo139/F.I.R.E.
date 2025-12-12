import sys
import os
import json
import logging
from flask import Flask, request, jsonify
from llama_cpp import Llama
from huggingface_hub import hf_hub_download

# CONFIG
HF_REPO_ID = os.environ.get("HF_REPO_ID", "TTorcikofan/parameterextractor")
HF_MODEL_FILENAME = os.environ.get("HF_MODEL_FILENAME", "model_straz_final.Q4_K_M.gguf")

N_GPU_LAYERS = int(os.environ.get("N_GPU_LAYERS", -1))
N_CTX = 2048

app = Flask(__name__)
llm = None
model_ready = False

PROMPT_TEMPLATE = """Poniżej znajduje się opis zdarzenia alarmowego. Przeanalizuj treść i wygeneruj poprawny obiekt JSON zawierający sklasyfikowane parametry (isFire, isOverSecondFloor, isOverTwoCasualties, isHazmat, incidentLocationCategory).

### Opis:
{description}

### Wynik JSON:
"""

def load_model():
    global llm, model_ready
    
    try:
        model_path = hf_hub_download(
            repo_id=HF_REPO_ID,
            filename=HF_MODEL_FILENAME
        )
        llm = Llama(
            model_path=model_path,
            n_gpu_layers=N_GPU_LAYERS,
            n_ctx=N_CTX,
            verbose=False
        )
        model_ready = True
        print("Servers ready", file=sys.stderr)
        
    except Exception as e:
        print(f"Error while loading model: {e}", file=sys.stderr)
        sys.exit(1)

load_model()

def run_inference(description: str) -> dict:
    full_prompt = PROMPT_TEMPLATE.format(description=description)
    
    output = llm.create_completion(
        prompt=full_prompt,
        max_tokens=200,
        temperature=0.1,
        stop=["}"],
        echo=False
    )
    
    text = output['choices'][0]['text'].strip()
    if not text.endswith("}"): text += "}"
    if "{" in text: text = text[text.find("{"):]

    try:
        return json.loads(text)
    except json.JSONDecodeError:
        return {"error": "Invalid JSON", "raw": text}

@app.route('/health', methods=['GET'])
def health_check():
    if not model_ready:
        return jsonify({"status": "loading"}), 503
    return jsonify({"status": "ready"}), 200

@app.route('/classify_description', methods=['POST'])
def classify_description():
    if not model_ready:
        return jsonify({"error": "Model loading"}), 503

    data = request.get_json()
    if not data or 'description' not in data:
        return jsonify({"error": "Missing 'description'"}), 400

    return jsonify(run_inference(data['description']))

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=False)
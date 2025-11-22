import os
import sys
from transformers import AutoModelForCausalLM, AutoTokenizer

MODEL_NAME = os.environ.get("HF_MODEL_NAME")

if __name__ == "__main__":
    if not MODEL_NAME:
        print("Missing 'HF_MODEL_NAME' env variable. Check your Dockerfile definition", file=sys.stderr)
        sys.exit(1)

    print(f"Downloading model {MODEL_NAME}...")

    try:
        AutoModelForCausalLM.from_pretrained(MODEL_NAME)
        AutoTokenizer.from_pretrained(MODEL_NAME)
        print("Model successfully downloaded and cached in Hugging Face cache.")
    except Exception as e:
        print(f"Error during model loading: {e}", file=sys.stderr)
        sys.exit(1)

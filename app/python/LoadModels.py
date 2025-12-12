import os
import sys
from huggingface_hub import hf_hub_download

REPO_ID = os.environ.get("HF_REPO_ID")
FILENAME = os.environ.get("HF_MODEL_FILENAME")

if __name__ == "__main__":
    if not REPO_ID or not FILENAME:
        print("Missing HF environment variables.", file=sys.stderr)
        sys.exit(1)

    print(f"Downloading {FILENAME} from {REPO_ID} to cache...")

    try:
        # This will download and cache the model file to the local Hugging Face cache
        path = hf_hub_download(repo_id=REPO_ID, filename=FILENAME)
        print(f"Successfully cached at: {path}")
    except Exception as e:
        print(f"Error downloading model: {e}", file=sys.stderr)
        sys.exit(1)
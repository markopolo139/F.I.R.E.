FROM python:3.13-slim

ENV PYTHONDONTWRITEBYTECODE=1 \
    PYTHONUNBUFFERED=1

WORKDIR /app

RUN apt-get update && apt-get install -y \
    build-essential \
    cmake \
    && rm -rf /var/lib/apt/lists/*

COPY python/requirements.txt requirements.txt

# Change if GPU neeeded
RUN pip install --no-cache-dir -r requirements.txt

ENV HF_REPO_ID="Torcikofan/parameterextractor"
ENV HF_MODEL_FILENAME="model_straz_final.Q4_K_M.gguf"

COPY python/LoadModels.py /tmp/LoadModels.py
RUN python /tmp/LoadModels.py

COPY python/LlmClassificationServer.py .

EXPOSE 5000
CMD ["python", "LlmClassificationServer.py"]
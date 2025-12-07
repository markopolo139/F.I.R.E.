FROM python:3.13-slim

# Optimizes performance by disabling generation of __pycache__ files
ENV PYTHONDONTWRITEBYTECODE=1 \
# Enables instant logs
    PYTHONUNBUFFERED=1

ARG USE_CUDA=false

WORKDIR /app

COPY python/requirements.txt requirements.txt
RUN if [ "$USE_CUDA" = "true" ] ; then \
        pip install --no-cache-dir -r requirements.txt ; \
    else \
        # Installing lightweight, CPU-only torch (without CUDA)
        pip install --no-cache-dir -r requirements.txt --extra-index-url https://download.pytorch.org/whl/cpu ; \
    fi

ENV HF_MODEL_NAME="eryk-mazus/polka-1.1b"

COPY python/LoadModels.py /tmp/LoadModels.py
RUN python /tmp/LoadModels.py

COPY model ./model

COPY python/. .

EXPOSE 5000
CMD ["python", "LlmClassificationServer.py"]

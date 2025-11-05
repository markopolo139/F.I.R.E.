FROM python:3.13.5
WORKDIR /app
COPY python/requirements.txt requirements.txt
RUN pip install --no-cache-dir -r requirements.txt
COPY model ./model
COPY python/. .
EXPOSE 5000
CMD ["python", "LlmClassificationServer.py"]

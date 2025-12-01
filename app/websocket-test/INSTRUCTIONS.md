# How to run the WebSocket test

This document provides instructions on how to run the JavaScript WebSocket test script.

## 1. Prerequisites

- Make sure you have [Node.js](https://nodejs.org/) installed.
- Make sure you have Python installed with `pip`.

## 2. Setup

### Step 2.1: Install JavaScript dependencies

Navigate to the `websocket-test` directory and install the required Node.js packages.

```bash
cd websocket-test
npm install
```

### Step 2.2: Install Python dependencies

Navigate to the `python` directory and install the required Python packages.

```bash
cd ../python
pip install -r requirements.txt
```

## 3. Running the test

The test requires three components to be running: the Python LLM service, the Java Spring Boot application, and the JavaScript test script.

### Step 3.1: Start the Python LLM service

In a new terminal, navigate to the `python` directory and run the classification server.

```bash
python LlmClassificationServer.py
```

You should see output indicating that the server is running.

### Step 3.2: Start the Spring Boot application

In another new terminal, from the root of the project (`app` directory), run the Spring Boot application using the Gradle wrapper.

On Windows:
```bash
.\gradlew.bat bootRun
```

On macOS/Linux:
```bash
./gradlew bootRun
```

Wait for the application to start. You should see "Started Application in..." in the logs.

### Step 3.3: Run the WebSocket test script

Finally, in a third terminal, navigate to the `websocket-test` directory and run the test script.

```bash
npm test
```

You will see the script connect to the WebSocket, send a message, and print the recommendations it receives from the server.

```
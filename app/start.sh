#!/bin/bash

# --- Path Configuration ---
# Assuming the script is run from the 'app' directory
PYTHON_DIR="./python"
PYTHON_SCRIPT="useAiModel.py"
GRADLE_WRAPPER="./gradlew" # Use the standard gradlew wrapper

# Cleanup function - essential for safely stopping the Python process
cleanup() {
    echo ""
    echo "--- Stopping Applications ---"
    if [ -n "$PYTHON_PID" ]; then
        echo "Stopping Python service (PID: $PYTHON_PID)..."
        kill "$PYTHON_PID" 2>/dev/null
    fi
    echo "Cleanup finished."
}

# Trap signals (Ctrl+C, EXIT) to ensure the cleanup function runs
trap cleanup EXIT

# ----------------------------------------------------
# 1. Start the LLM Python Service in the background
# ----------------------------------------------------
echo "--- 1. Starting LLM Python Service ---"
nohup python "$PYTHON_DIR/$PYTHON_SCRIPT" > "$PYTHON_DIR/python.log" 2>&1 &

PYTHON_PID=$!
echo "Python service started in the background (PID: $PYTHON_PID). Logs are in: $PYTHON_DIR/python.log"


# ----------------------------------------------------
# 2. Start the Spring Boot Application
# ----------------------------------------------------
echo "--- 2. Starting Spring Boot Application ---"

"$GRADLE_WRAPPER" bootRun
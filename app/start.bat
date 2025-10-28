@echo off
REM --- Path Configuration ---
REM Assuming the script is run from the 'app' directory
SET PYTHON_DIR=python
SET PYTHON_SCRIPT=LlmClassificationServer.py
SET GRADLE_WRAPPER=.\gradlew.bat

echo.
echo --- 1. Starting LLM Python Service ---
REM The 'start' command runs the Python script in a separate window, allowing the current window to continue.
start "LLM API Server" python %PYTHON_DIR%\%PYTHON_SCRIPT%

echo.
echo --- 2. Starting Spring Boot Application ---
%GRADLE_WRAPPER% bootRun

echo.
echo --- Spring Application Stopped ---
echo To stop the Python service, you must manually close the "LLM API Server" window that opened earlier.
pause

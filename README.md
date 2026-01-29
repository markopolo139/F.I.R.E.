# F.I.R.E.

## Requirements

Before installing the application, ensure you have the following software and keys prepared:

* **Docker** and **Docker Compose** installed on your machine.
* **Node.js** and **npm** installed (required for the frontend).
* A **Google Cloud Platform API Key**.
    * **Important:** You must enable **Google Maps API services** (e.g., Geocoding API, Directions API, Distance Matrix API) for this key in your Google Cloud Console.

## Installation Guide

Follow these steps to configure and run the entire application (Backend and Frontend).

### 1. Configure Environment Variables (Backend)

The application uses a `.env` file to manage configuration settings, including your API keys and database credentials.

1.  Locate the `.env.example` file in the root directory of the project.
2.  Create a copy of this file and name it `.env`:
    ```bash
    cp .env.example .env
    ```
3.  Open the newly created `.env` file in a text editor.
4.  **Set the Google Maps API Key:**
    Find the line starting with `Maps_API_KEY`. Replace `dummy_key` with your valid Google Cloud API key.
    ```properties
    GOOGLE_MAPS_API_KEY=AIzaSyB...YourActualKey...
    ```
    *Note: Ensure this key has the necessary Google Maps services enabled in your Google Cloud Console.*

### 2. Backend Installation (Docker)

Use Docker Compose to build and start the backend services (Database, Java API, Python LLM service).

1.  **Optional (GPU Support):** If you have a compatible NVIDIA GPU and wish to use it for the LLM service, copy the override file:
    ```bash
    cp app/docker-compose.override.yml.example docker-compose.override.yml
    ```

2.  **Build and Run:**
    Run the following command in the root directory:
    ```bash
    docker-compose up --build
    ```
    *Note: The backend services will be available on port `8080`, `5000`, and `5432`.*

### 3. Frontend Installation (npm)

The frontend is an Angular application that needs to be run locally to connect to the Dockerized backend.

1.  Open a **new terminal** window (keep the Docker terminal running).
2.  Navigate to the frontend directory:
    ```bash
    cd frontend/fire-front
    ```
3.  Install the required dependencies:
    ```bash
    npm install
    ```
4.  Start the development server:
    ```bash
    npm start
    ```

### 4. Accessing the Application

Once both the backend (Docker) and frontend (npm) are running:

1.  Open your web browser.
2.  Navigate to: **http://localhost:4200/**

The application should now be fully operational.

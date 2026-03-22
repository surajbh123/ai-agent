# Python Project Setup

This guide provides instructions on how to set up and run this Python project.

## 1. Create a Virtual Environment

First, create a virtual environment to isolate the project's dependencies. Run the following command in the root directory of the project:

```bash
python -m venv .venv
```

## 2. Activate the Virtual Environment

Before you can install dependencies or run the application, you need to activate the virtual environment.

**On Windows:**

```bash
.venv\Scripts\activate
```

**On macOS and Linux:**

```bash
source .venv/bin/activate
```

You will know the virtual environment is active when you see `(.venv)` at the beginning of your command prompt.

## 3. Install Dependencies

With the virtual environment active, install the required dependencies from the `requirements.txt` file:

```bash
pip install -r requirements.txt
```

## 4. Run the Application

To run the application, execute the following command:

```bash
# Replace 'your_app_file.py' with the actual name of your application's main file.
python your_app_file.py
```

### Freeze the dependencies to `requirements.txt`:

```bash
pip freeze > requirements.txt
```

### Ollama Command
```powershell
taskkill /F /IM ollama.exe
ollama ps
ollama serve nuextract --watch
# set GPU support for Ollama
setx OLLAMA_GPU 1
# check GPU support
nvidia-smi
``
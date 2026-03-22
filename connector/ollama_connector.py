import ollama
import time

def get_ai_response(prompt_text, model = 'mistral-nemo'):
  try:
    response = ollama.chat(model=model, messages=[
      {
        'role': 'user',
        'content': prompt_text,
      },
    ])
    return response['message']['content']
  except Exception as e:
    return f"An error occurred: {e}"

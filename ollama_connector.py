import ollama
import time

def get_nuextract_response(prompt_text):

  try:
    response = ollama.chat(model='nuextract', messages=[
      {
        'role': 'user',
        'content': prompt_text,
      },
    ])
    return response['message']['content']
  except Exception as e:
    return f"An error occurred: {e}"

if __name__ == '__main__':
  # Example usage:
  prompt = "Extract the name and address from this text: John Doe lives at 123 Main street Anytown, USA."
  while True:
    get_nuextract_response(prompt)
    # print(get_nuextract_response(prompt))
    time.sleep(0.01)

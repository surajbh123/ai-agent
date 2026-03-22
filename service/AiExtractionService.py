import time
from pathlib import Path

from connector import get_ai_response
from file_reader import find_repo_root, create_text_from_array_of_lines, read_java_class_body


def extract_data_from_api():
    print("\n")
    start = find_repo_root()
    print(f"Repo root: {start}\n")

    # avoid the '\d' escape warning by using forward slashes (or r'...' raw string)
    relative_file_list = Path('resources') / 'CommonApiJavaFileList.txt'

    # join paths with Path '/' (not '+')
    full_file_list = start / relative_file_list
    with open(full_file_list, 'r', encoding='utf-8') as f:
        for file_name in f:
            print(file_name.strip())
            java_class = create_text_from_array_of_lines(read_java_class_body(file_name))
            prompt = build_ai_prompt(java_class)
            time.sleep(5)
            ai_response = get_ai_response(prompt)
            print(ai_response)

def build_ai_prompt(java_class : str) -> str:
    # print("\n")
    start = find_repo_root()
    relative_path = Path('resources') / 'extractApiNames.prompt'
    full_path = start / relative_path
    # read file and get in multiline text as string
    prompt_txt = ''
    with open(full_path, 'r', encoding='utf-8') as f:
        for file_name in f:
            prompt_txt += file_name.strip() + '\n'
    prompt_txt += java_class
    prompt_txt += "\n</java_class>"
    # print(prompt_txt)
    return prompt_txt

if __name__ == "__main__":
    extract_data_from_api()

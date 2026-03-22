from __future__ import annotations

import re
from typing import Dict, List, Optional

# python
from pathlib import Path
from typing import Iterable


SINGLE_AT_WORD_RE: re.Pattern = re.compile(r'^\s*@\w+\s*$')                 # @Word



def find_repo_root(start: Path | None = None, markers: Iterable[str] | None = None) -> Path:
    if markers is None:
        markers = (".git", "build.gradle", "settings.gradle", "gradlew", "gradlew.bat", "pyproject.toml", "setup.py")
    start = Path(start) if start else Path(__file__).resolve().parent
    start = start.resolve()
    for p in (start, *start.parents):
        for m in markers:
            if (p / m).exists():
                return p
    return Path.cwd()


"""
// only read class body fields
public class MyClass {
    private int myField;
    private int myField2;
}
"""


def read_java_class_body(path: str, encoding: str = "utf-8") -> List[str]:
    repo_root = find_repo_root()
    out_put: List[str] = []
    repo_root = Path(repo_root) if repo_root is not None else find_repo_root()
    p = Path(str(path).strip())
    final_path = p.resolve() if p.is_absolute() else (repo_root / p).resolve()
    if not final_path.exists():
        raise FileNotFoundError(f"Java file not found: {final_path}")
    path = Path(final_path)
    #     read lines of the file
    keywords = ["private", "public", "protected"]
    with open(path, 'r', ) as f:
        lines = f.readlines()
        for line in lines:
            # if line starts with package or import skip the line
            if line.strip() == '':
                continue
            if line.strip().startswith("package") or line.strip().startswith("import"):
                continue
            if check_if_class_declaration_line(line):
                out_put.append(line)
                continue
            if SINGLE_AT_WORD_RE.match(line):
                continue
            if line.startswith('@'):
                out_put.append(line.strip())
                continue
            # if line.endswith(";") and not lines.:
            #     out_put.append(line.strip())
            #     continue
            out_put.append(line.strip())
            # print(line.strip())
    return out_put


def check_if_class_declaration_line(line: str) -> bool:
    keywords = ["private", "public", "protected", "abstract"]
    return any(keyword.lower() in line.lower() for keyword in
               keywords) and "class".lower() in line.lower() and "{" in line.lower()


def create_text_from_array_of_lines(lines: List[str]) -> str:
    return '\n'.join(lines)


if __name__ == "__main__":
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
            print(create_text_from_array_of_lines(read_java_class_body(file_name)))

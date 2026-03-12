from fastmcp import FastMCP
import subprocess
import os

mcp = FastMCP("PetClinic-Engineer")

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
PROJECT_PATH = os.path.abspath(os.path.join(BASE_DIR, "..", "projectAnalyzed"))

@mcp.tool()
def read_java_file(file_path: str) -> str:
    full_path = os.path.join(PROJECT_PATH, file_path)
    try:
        with open(full_path, "r") as f:
            return f.read()
    except Exception as e:
        return f"Error reading file: {e}"

@mcp.tool()
def run_petclinic_tests() -> str:
    try:
        result = subprocess.run(
            ["./mvnw", "test"], 
            cwd=PROJECT_PATH, 
            capture_output=True, 
            text=True
        )
        return result.stdout + "\n" + result.stderr
    except Exception as e:
        return f"Error running tests: {e}"

@mcp.tool()
def write_new_test(file_path: str, content: str) -> str:
    full_path = os.path.join(PROJECT_PATH, file_path)
    os.makedirs(os.path.dirname(full_path), exist_ok=True)
    try:
        with open(full_path, "w") as f:
            f.write(content)
        return f"Successfully wrote test to {file_path}"
    except Exception as e:
        return f"Error writing file: {e}"

if __name__ == "__main__":
    mcp.run(transport="sse")
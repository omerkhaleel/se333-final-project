# AI-Powered Software Engineering: PetClinic MCP Agent

## 1. Project Overview
This project integrates an AI agent into the development workflow using the Model Context Protocol (MCP). By providing a Large Language Model (LLM) with custom tools, it autonomously analyzes Java source code, generates JUnit tests, and executes Maven builds. A key feature of this system is the autonomous feedback loop: the agent reads terminal errors and self-corrects code formatting issues to ensure a successful build.

## 2. Complete MCP Tool API Documentation
The AI agent is powered by a Python `FastMCP` server located in `CodeBase/server.py`. It exposes three primary tools:

* **`read_java_file(file_path: str) -> str`**
  * **Description:** Reads and returns the contents of a specified Java file. Used by the AI to analyze the codebase before generating tests.
* **`write_new_test(file_path: str, content: str) -> str`**
  * **Description:** Injects newly generated AI test code directly into the Spring PetClinic test directory.
* **`run_petclinic_tests() -> str`**
  * **Description:** Executes `./mvnw test` and returns the `stdout` and `stderr`. This allows the AI to react to test failures or formatting errors in real-time.

## 3. Installation and Configuration Guide
### Prerequisites
* Python 3.10+
* `uv` (Fast Python package installer)
* Java 17+ (for Spring PetClinic)

### Setup Instructions
1. **Navigate to the server directory:**
   `cd CodeBase`
2. **Create the environment:**
   `uv venv`
3. **Activate the environment:**
   `source .venv/bin/activate`
4. **Install dependencies:**
   `uv pip install fastmcp`
5. **Start the MCP Server:**
   `python3 server.py`

## 4. Coverage Improvement Results
Through the use of these tools, the AI agent successfully improved the test coverage metrics for the `org.springframework.samples.petclinic.owner` package.

| Metric | Before AI | After AI | Improvement |
| :--- | :--- | :--- | :--- |
| **Branch Coverage** | 82% | 83% | +1% |
| **Total Project Coverage** | 84% | 85% | +1% |
| **Missed Instructions** | 107 | 105 | -2 |

## 5. Troubleshooting and FAQ
* **Q: Why did the AI run formatting tools?**
  * **A:** The project uses strict Checkstyle rules. The AI agent is programmed to recognize "Checkstyle" or "formatting" failures in the Maven output and automatically run `./mvnw spring-javaformat:apply` to fix them.
* **Q: How is the tool auditable?**
  * **A:** All changes made by the AI are tracked in the Git history with specific commit messages detailing the test generation and coverage improvements.

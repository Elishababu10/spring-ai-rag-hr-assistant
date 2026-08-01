# AI HR Assistant using Spring AI, RAG and MCP

AI HR Assistant is an AI-powered application built using **Spring Boot**, **Spring AI**, **Ollama**, **PostgreSQL PGVector**, and **Model Context Protocol (MCP)**.

The application can:
- Answer HR policy questions using Retrieval Augmented Generation (RAG)
- Retrieve relevant information from HR documents
- Call external HR tools using MCP
- Get employee leave balance
- Apply leave for employees

---
## Project Modules

- **aihrassistant** – Spring AI application that performs RAG and communicates with the MCP server.
- **hr-mcp-server** – Spring AI MCP server exposing HR tools such as leave balance and leave application.

---
## Features

### Retrieval Augmented Generation (RAG)

- Reads HR policy documents
- Creates embeddings using Ollama
- Stores embeddings in PostgreSQL PGVector
- Retrieves relevant document chunks
- Generates context-aware responses using LLM

### Model Context Protocol (MCP)

Implemented MCP Client and MCP Server using Spring AI.

Available HR Tools:

- Get Leave Balance
- Apply Leave

Example Questions:

- What is the leave policy?
- Get leave balance of employee E101
- Apply 3 days sick leave for employee E101

---

## Architecture

```text
                     User
                       |
                       v
      AI HR Assistant (Spring Boot + Spring AI)
                       |
          +------------+-------------+
          |                          |
          v                          v
      RAG Pipeline              MCP Client
          |                          |
          v                          v
 PostgreSQL PGVector           MCP Server
          |                          |
          v                          v
    HR Policy Documents         HR Tools
```

---

## Tech Stack

- Java 17
- Spring Boot 3.5.8
- Spring AI 1.0.3
- Ollama (Llama 3.2)
- Ollama Embeddings (nomic-embed-text)
- PostgreSQL
- PGVector
- Spring AI MCP Client
- Spring AI MCP Server
- Maven

---

## Project Structure

```text
spring-ai-rag-hr-assistant

├── aihrassistant
│   ├── RAG Application
│   ├── MCP Client
│   └── REST APIs
│
└── hr-mcp-server
    ├── MCP Server
    ├── HR Tools
    └── Tool Configuration
```

---

## Example Queries

### HR Policy

```
What is the leave policy?
```

### Leave Balance

```
Get leave balance of employee E101
```

### Apply Leave

```
Apply 3 days sick leave for employee E101
```

---

## Future Enhancements

- Connect HR tools with PostgreSQL employee database
- Add JWT Authentication
- Build React Frontend
- Add Employee Profile APIs
- Add Attendance and Payroll Tools
- Integrate additional MCP tools

---

## Author

Developed as a learning project to explore Spring AI, Retrieval Augmented Generation (RAG), and Model Context Protocol (MCP).

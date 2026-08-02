# 🤖 AI HR Assistant using Spring AI, RAG & MCP

AI HR Assistant is an AI-powered application built using **Spring Boot**, **Spring AI**, **Ollama**, **PostgreSQL PGVector**, and **Model Context Protocol (MCP)**.

The application combines **Retrieval-Augmented Generation (RAG)** and **Model Context Protocol (MCP)** to answer HR policy questions from company documents and execute HR operations using AI tools.

---

# 🚀 Features

## 📄 Retrieval-Augmented Generation (RAG)

- Read HR Policy PDF
- Extract document text
- Split text into chunks
- Generate embeddings using **nomic-embed-text**
- Store embeddings in **PostgreSQL PGVector**
- Perform similarity search
- Generate context-aware answers using **Llama 3.2**

---

## 🔧 Model Context Protocol (MCP)

Implemented both **MCP Client** and **MCP Server** using Spring AI.

Available HR Tools:

- ✅ Get Employee Leave Balance
- ✅ Apply Leave for Employee

### Example Queries

```text
What is the leave policy?
```

```text
Get leave balance of employee E101
```

```text
Apply 3 days sick leave for employee E101
```

---

# 🏗️ Architecture

```text
                    User
                      │
                      ▼
     AI HR Assistant (Spring Boot + Spring AI)
                      │
          ┌───────────┴───────────┐
          │                       │
          ▼                       ▼
      RAG Pipeline           MCP Client
          │                       │
          ▼                       ▼
 PostgreSQL PGVector        HR MCP Server
          │                       │
          ▼                       ▼
 HR Policy Documents        HR Tools
                                    │
                     ┌──────────────┴──────────────┐
                     ▼                             ▼
             Leave Balance Tool          Apply Leave Tool
```

---

# ⚙️ Tech Stack

| Technology | Version |
|------------|----------|
| Java | 17 |
| Spring Boot | 3.5.8 |
| Spring AI | 1.0.3 |
| Ollama | Llama 3.2 |
| Embedding Model | nomic-embed-text |
| PostgreSQL | Latest |
| PGVector | Latest |
| Spring AI MCP Client | 1.0.3 |
| Spring AI MCP Server | 1.0.3 |
| Maven | Latest |

---

# 📁 Project Structure

```text
spring-ai-rag-hr-assistant/

├── aihrassistant/
│   ├── Chat Controller
│   ├── PDF Service
│   ├── Chunk Service
│   ├── Document Loader
│   ├── Vector Store
│   ├── RAG Configuration
│   └── MCP Client
│
└── hr-mcp-server/
    ├── HR Tools
    ├── Tool Configuration
    ├── MCP Server
    └── Spring Boot Application
```

---

# 🔄 RAG Flow

```text
User Question
      │
      ▼
Chat Controller
      │
      ▼
QuestionAnswerAdvisor
      │
      ▼
Vector Store
      │
      ▼
Similarity Search
      │
      ▼
Relevant Chunks
      │
      ▼
Llama 3.2
      │
      ▼
Final Response
```

---

# 🔄 MCP Flow

```text
User Question
      │
      ▼
Chat Controller
      │
      ▼
LLM
      │
      ▼
MCP Client
      │
      ▼
HR MCP Server
      │
      ▼
HR Tool Execution
      │
      ▼
Response Returned
```

---

# 💬 Sample Queries

### HR Policy

```text
What is the leave policy?
```

### Leave Balance

```text
Get leave balance of employee E101
```

### Apply Leave

```text
Apply 3 days sick leave for employee E101
```

### Combined Example

```text
According to the leave policy, apply 2 days of sick leave for employee E101.
```

---

# ✨ Future Enhancements

- Connect HR tools with PostgreSQL Employee Database
- JWT Authentication
- React Frontend
- Employee Profile Management
- Attendance Management
- Payroll Management
- Holiday Calendar Tool
- Email Notifications
- Multi-Agent AI Workflow
- Multiple MCP Server Integration

---

# 📚 Learning Outcomes

This project demonstrates:

- Spring AI ChatClient
- Retrieval-Augmented Generation (RAG)
- Vector Embeddings
- PostgreSQL PGVector
- Ollama Integration
- Model Context Protocol (MCP)
- MCP Client & MCP Server
- AI Tool Calling
- Spring Boot REST APIs
- Document-based Question Answering

---

# 👨‍💻 Author

Developed as a learning project to explore:

- Spring AI
- Retrieval-Augmented Generation (RAG)
- Model Context Protocol (MCP)
- Ollama
- PostgreSQL PGVector
- AI Tool Calling
- Large Language Models (LLMs)

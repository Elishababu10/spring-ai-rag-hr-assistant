AI HR Assistant using Spring AI, RAG & MCP

An AI-powered HR Assistant built with Spring Boot, Spring AI, Ollama, PostgreSQL PGVector, and Model Context Protocol (MCP).

The application combines Retrieval-Augmented Generation (RAG) with Model Context Protocol (MCP) to answer HR policy questions from documents and execute HR operations through AI-powered tools.

🚀 Features
📄 Retrieval-Augmented Generation (RAG)
Reads HR policy documents (PDF)
Splits documents into chunks
Generates embeddings using nomic-embed-text
Stores embeddings in PostgreSQL PGVector
Retrieves relevant document chunks
Generates accurate responses using Llama 3.2
🔧 Model Context Protocol (MCP)

Implemented both MCP Client and MCP Server using Spring AI.

Available AI Tools:

✅ Get Employee Leave Balance
✅ Apply Leave for Employee

Example Queries:

What is the leave policy?
Get leave balance of employee E101
Apply 3 days sick leave for employee E101
🏗️ Architecture
                         User
                           │
                           ▼
         AI HR Assistant (Spring Boot + Spring AI)
                           │
            ┌──────────────┴──────────────┐
            │                             │
            ▼                             ▼
       RAG Pipeline                 MCP Client
            │                             │
            ▼                             ▼
   PostgreSQL + PGVector           MCP Server
            │                             │
            ▼                             ▼
    HR Policy Documents             HR Tools
                                          │
                        ┌─────────────────┴─────────────────┐
                        ▼                                   ▼
                Leave Balance Tool                 Apply Leave Tool
🛠️ Tech Stack
Technology	Version
Java	17
Spring Boot	3.5.8
Spring AI	1.0.3
Ollama	Llama 3.2
Embedding Model	nomic-embed-text
PostgreSQL	Latest
PGVector	Latest
MCP Client	Spring AI
MCP Server	Spring AI
Maven	Build Tool
📁 Project Structure
spring-ai-rag-hr-assistant/

├── aihrassistant/
│   ├── RAG Pipeline
│   ├── MCP Client
│   ├── REST Controllers
│   ├── Vector Store
│   └── Chat APIs
│
└── hr-mcp-server/
    ├── MCP Server
    ├── HR Tools
    ├── Tool Configuration
    └── Leave Management APIs
🔄 Application Flow
RAG Flow
User Question
      │
      ▼
QuestionAnswerAdvisor
      │
      ▼
PGVector Similarity Search
      │
      ▼
Relevant Document Chunks
      │
      ▼
Llama 3.2
      │
      ▼
Response
MCP Flow
User Question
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
Response
💬 Sample Queries
HR Policy
What is the leave policy?
Leave Balance
Get leave balance of employee E101
Apply Leave
Apply 3 days sick leave for employee E101
Combined RAG + MCP
According to the leave policy, apply 2 days of sick leave for employee E101.
✨ Future Enhancements
Connect HR tools with PostgreSQL employee database
JWT Authentication & Authorization
React Frontend
Employee Profile Management
Attendance Management
Payroll Management
Holiday Calendar Tool
Email Notifications
Multi-Agent AI Workflow
Multi-MCP Server Integration
🎯 Learning Outcomes

This project demonstrates:

Spring AI ChatClient
Retrieval-Augmented Generation (RAG)
Vector Embeddings
PostgreSQL PGVector
Ollama Integration
MCP Client & MCP Server
AI Tool Calling
Spring Boot REST APIs
Document-based Question Answering
👨‍💻 Author

Developed as a learning project to explore Spring AI, Retrieval-Augmented Generation (RAG), Model Context Protocol (MCP), Ollama, and Vector Databases by building an end-to-end AI-powered HR Assistant.

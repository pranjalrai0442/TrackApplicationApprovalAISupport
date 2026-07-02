# AISupportService — AI/RAG Microservice

A dedicated Spring Boot microservice providing AI-powered Q&A and FAQ support for the TrackApplication department approval system. Uses Retrieval-Augmented Generation (RAG) to answer queries by retrieving relevant context from PDF documents and structured database records.

## Features

- RAG pipeline with query rewriting and multi-query expansion
- Vector similarity search using pgvector for document retrieval
- PDF document ingestion and processing
- Dual LLM provider support — Ollama (local) and Gemini
- Context-aware response generation
- Standalone deployable service, communicates with main app via REST

## Architecture

This is one of two independently deployable microservices:

| Service | Description | Port |
|---|---|---|
| **TrackApplicationApproval** | Core application service — handles users, applications, approval workflow | 8080 |
| **AISupportService** (this repo) | Dedicated AI/RAG support service — handles Q&A and document-based queries | 8081 |

## RAG Pipeline

```
User Query
    ↓
Query Rewriting (RewriteQueryTransformer)
    ↓
Multi-Query Expansion (MultiQueryExpander)
    ↓
Vector Similarity Search — pgvector (top-K, cosine distance)
    ↓
Document Joining (ConcatenationDocumentJoiner)
    ↓
Context-Aware Augmentation (ContextualQueryAugmenter)
    ↓
LLM Response Generation (Ollama / Gemini)
    ↓
Response + DB Tool Calls if needed
```

## Tech Stack

- **Backend:** Java 21, Spring Boot 4.x, Spring AI 2.0
- **LLMs:** Ollama (mxbai-embed-large for embeddings), Gemini 2.5 Flash (chat)
- **Vector Store:** pgvector (PostgreSQL extension)
- **Document Processing:** Spring AI PDF Document Reader
- **Database:** PostgreSQL
- **Tools:** Maven, Docker

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/aisupport/{message}` | Submit a query to the RAG pipeline and get AI response |

## Getting Started

### Prerequisites
- Java 21
- PostgreSQL with pgvector extension enabled on port 5433
- Ollama running locally on port 11434 with `mxbai-embed-large` model pulled
- Gemini API key

### Setup

1. Clone the repository:
```bash
git clone https://github.com/pranjalrai0442/AISupportService.git
cd AISupportService
```

2. Pull the Ollama embedding model:
```bash
ollama pull mxbai-embed-large
```

3. Configure `application.properties` with your credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/vectordb
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.ai.google.genai.api-key=your_gemini_api_key
spring.ai.ollama.base-url=http://localhost:11434
```

4. Run the service:
```bash
mvn spring-boot:run
```

The service starts on `http://localhost:8081`

### Example Request
```
GET http://localhost:8081/aisupport/What is the status of application 5?
```

## Related Repository

- [TrackApplicationApproval](https://github.com/pranjalrai0442/TrackApplicationApproval) — The main application service this AI microservice supports

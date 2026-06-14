## Tools
### Minio UI :
- http://localhost:9223/browser/financial-documents
- login : root
- password : rootpass123

### Kafka UI:
- http://localhost:8081/ kafka-topics-ui

### Ollama :
- Download https://ollama.com/ & Install ollama
- https://ollama.com/search?c=embedding for Embedding models
- https://ollama.com/search?c=thinking for LLM models

- ollama pull nomic-embed-text (https://ollama.com/library/nomic-embed-text)
- ollama pull qwen3.5:2b
- ollama list
- ls -lah ~/.ollama/
- ollama show nomic-embed-text
    - embedding length    768
    - ALTER TABLE vector_store ALTER COLUMN embedding TYPE vector(768);

visite : http://localhost:11434/ make sure its running

# Architecture Flow RAG

This project implements a **RAG (Retrieval-Augmented Generation) ingestion pipeline** that:

- Reads PDF files directly from Amazon S3
- Extracts text content in memory (no temporary files)
- Splits text into chunks for better retrieval
- Generates embeddings using Spring AI
- Stores embeddings in PostgreSQL using PGVector

## 1. Architecture Diagram (Logical View)

- → S3 (PDF Upload)
- → Event Trigger (Kafka / S3 Event)
- → Spring Boot Listener
- → S3 InputStream Reader
- → PDF Text Extraction
- → Text Processing Layer
- → Text Chunking (Splitter)
- → Embedding Model (OpenAI / Gemini)
- → PostgreSQL (PGVector)

---

## 2. RAG Query Flow (Runtime)

When a user asks a question:

1. User Query
2. Query converted to embedding
3. Similarity search in PGVector
4. Top-K chunks retrieved
5. LLM generates final answer

---

## 3. Design Principles

- Streaming only (no temp files)
- Chunk-based embedding for better retrieval
- Event-driven ingestion for scalability
- Metadata stored with vectors (source, key, bucket)
- Separation of ingestion vs query flow

---

## 4. Key Components

| Component | Responsibility |
|----------|----------------|
| Amazon S3 | File storage |
| Kafka / S3 Event | Trigger ingestion |
| Spring Boot Listener | Event processing |
| PDFBox | Text extraction |
| TokenTextSplitter | Chunking |
| Spring AI | Embeddings |
| PGVector | Vector storage |

---

## 5. Output

After ingestion:
- PDF is converted into multiple vector chunks
- Stored in PostgreSQL
- Available for semantic search (RAG)


## 6. Reference Links
- https://medium.com/@saphynogenov/spring-ai-simple-and-flexible-rag-with-advisor-strategies-b559bacd053b
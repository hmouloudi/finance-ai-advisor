## Tools
### Minio UI :
- http://localhost:9223/browser/financial-documents
- login : root
- password : rootpass123

### Kafka UI:
- http://localhost:8081/ kafka-topics-ui

### LM Studio : 
http://localhost:1234/v1/models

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

### PG Vector
CREATE EXTENSION IF NOT EXISTS vector;

CREATE TABLE IF NOT EXISTS vector_store (
id UUID PRIMARY KEY,
content TEXT,
metadata JSON,
embedding VECTOR(768)
);

### Gemeni
- https://aistudio.google.com/
- EXPORT API Key GEMINI_API_KEY
- echo 'export GEMINI_API_KEY="your-api-key-here"' >> ~/.zshrc && source ~/.zshrc
- 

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



Here are your 4 agent Skill files, ready to drop into your Spring Boot app under .claude/skills/:
Directory structure to use:
.claude/skills/
├── fundamental-agent/SKILL.md
├── technical-agent/SKILL.md
├── news-agent/SKILL.md
└── macro-agent/SKILL.md
Here's a summary of what each one covers:

- fundamental-agent — Walks the AI through income statements, balance sheets, and cash flow analysis, computes key ratios (P/E, ROE, Debt/Equity, FCF yield, etc.), runs DCF/comps valuation models, and produces an intrinsic value estimate with bull/bear verdict.
- technical-agent — Covers trend analysis (MAs, ADX), support/resistance mapping, Fibonacci levels, momentum oscillators (RSI, MACD, Stochastic), volume analysis (OBV, VWAP), and chart pattern recognition. Outputs a structured trade setup with entry, stop, and targets.
- news-agent — Defines a tiered source hierarchy (Reuters → Bloomberg → SEC EDGAR), provides search query templates, categorizes news by type (earnings, analyst actions, regulatory, M&A), rates sentiment and market impact, and produces a prioritized news brief with upcoming catalyst calendar.
- macro-agent — Maps the global economic cycle phase, covers 5 major central banks and their policy stances, analyzes inflation metrics and yield curve shape, identifies geopolitical risks, and translates everything into a cross-asset positioning table with a top macro trade idea.
# 🌌 AI Knowledge Board (Core Engine)

Industrial-grade AI reasoning engine powered by **Spring Boot 3.5** and **Java 21 (Virtual Threads)**. This repository serves as the high-fidelity synthesis core for the Research Discovery Hub.

## 🌟 Technical Highlights
- **Java 21 Virtual Threads (Project Loom)**: Architected for extreme concurrency and low-latency handling of heavy AI workloads.
- **Dual-Intelligence Pipeline**: Orchestrates reasoning via **NVIDIA NIM** (Llama 3.1 / Nemotron) as the primary provider, with a silent failover to **Google Gemini 3 Flash**.
- **Atomic Knowledge Synthesis**: Converts source documents (PDFs) into high-density "Wiki Nodes" for precise context injection.
- **Apache PDFBox Integration**: High-fidelity text extraction from academic and technical papers.

## 🛠️ Tech Stack
- **Framework**: Spring Boot 3.5.x
- **Runtime**: OpenJDK 21
- **AI Providers**: NVIDIA NIM & Google Gemini API
- **Persistence**: H2 Hybrid (Local) / Persistence via JPA
- **API**: Reactive WebClient for non-blocking AI orchestration

## 🚀 Deployment (Hugging Face Docker)
This core is optimized for Hugging Face Docker Spaces.
1. **Exposed Port**: `7860` (automatically detected).
2. **Required Environment Variables**:
   - `NVIDIA_API_KEY`: Your NVIDIA NIM key.
   - `GEMINI_API_KEY`: Your Google AI key.
3. **Internal Architecture**: The engine handles Multi-part PDF uploads and serves REST endpoints for synthesis and Chat-over-Wiki logic.

## 📡 API Endpoints
- `POST /api/pdf/extract`: High-fidelity text retrieval.
- `POST /api/qna/synthesize`: AI-driven knowledge node generation.
- `POST /api/qna/ask`: Context-aware research reasoning.
- `POST /api/literature/search`: Discovery across arXiv and Semantic Scholar.

## 🔗 Credits
- **Architect**: [Ashutosh]
- **Concept**: Atomic knowledge compilation inspired by Andrej Karpathy.

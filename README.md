# 🌌 AI Knowledge Board (Core Engine)

**🚀 Live API:** [https://research-wiki-interface.onrender.com](https://research-wiki-interface.onrender.com)  
**🖥️ Live UI:** [https://ai-knowledge-board-ui.vercel.app](https://ai-knowledge-board-ui.vercel.app)

Industrial-grade AI reasoning engine powered by **Spring Boot 3.5** and **Java 21 (Virtual Threads)**. This repository serves as the high-fidelity synthesis core for the Research Discovery Hub.

## 🌟 Technical Highlights
- **Java 21 Virtual Threads (Project Loom)**: Architected for extreme concurrency and low-latency handling of heavy AI workloads.
- **Dual-Intelligence Pipeline**: Orchestrates reasoning via **NVIDIA NIM** (Llama 3.1 / Nemotron) as the primary provider, with a silent failover to **Google Gemini 3 Flash**.
- **Atomic Knowledge Synthesis**: Converts source documents (PDFs) into high-density "Wiki Nodes" for precise context injection.

## 🛠️ Tech Stack
- **Framework**: Spring Boot 3.5.x
- **Runtime**: OpenJDK 21
- **AI Providers**: NVIDIA NIM & Google Gemini API
- **Deployment**: Render (Docker Service)

## 🔗 Credits
- **Architect**: [Ashutosh]
- **Interface**: [ai-knowledge-board-ui](https://github.com/Ashutosh-AIBOT/ai-knowledge-board-ui)

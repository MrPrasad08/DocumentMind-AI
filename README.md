# 🚀 DocuMind AI – Chat with Your PDFs

### 💡 An AI-Powered PDF Assistant Built with Java, Spring Boot, React & Google Gemini

<p align="center">
  <b>Upload your PDF. Ask questions. Get intelligent answers.</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-25-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring%20Boot-4.1.3-brightgreen?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/React-18-blue?style=for-the-badge&logo=react" />
  <img src="https://img.shields.io/badge/Google-Gemini-blue?style=for-the-badge&logo=google" />
  <img src="https://img.shields.io/badge/PostgreSQL-PGVector-316192?style=for-the-badge&logo=postgresql" />
</p>

---

## 🌐 Live Demo

- **Frontend:** https://document-mind-ai.vercel.app/
- **Backend:** https://documentmind-ai.onrender.com

---

## 📌 About The Project

**DocuMind AI** is a full-stack AI-powered application that allows users to upload PDF documents and interact with their content using natural language.

Instead of manually reading lengthy PDF documents, users can simply upload a PDF and ask questions to receive relevant, AI-generated answers based on the document content.

The application uses **Retrieval-Augmented Generation (RAG)** to retrieve relevant information from uploaded documents and generate contextual responses using Google Gemini.

### 🎯 Project Objective

The main objective of DocuMind AI is to make document understanding faster, easier, and smarter using Artificial Intelligence.

---

## ✨ Key Features

- 📄 **PDF Upload** – Upload PDF documents through an interactive interface.
- 🧠 **AI-Powered Chat** – Ask questions about uploaded documents.
- 🔍 **Semantic Search** – Find relevant information based on meaning, not just keywords.
- 📝 **AI Document Summary** – Generate summaries of document content.
- ⚡ **Vector Search** – Retrieve relevant document chunks using PGVector.
- 🤖 **Google Gemini Integration** – Generate intelligent answers using Gemini.
- 🔗 **REST API Integration** – Connect frontend and backend using Axios.
- ☁️ **Cloud Deployment** – Deployed frontend, backend, and database using cloud platforms.

---

## 🛠️ Tech Stack

### 🎨 Frontend

| Technology | Purpose |
|---|---|
| React.js | Building the user interface |
| JavaScript | Frontend programming |
| HTML5 | Application structure |
| CSS3 | Styling and responsive design |
| Axios | HTTP communication with backend |
| Vite | Frontend development and build tool |

### ⚙️ Backend

| Technology | Purpose |
|---|---|
| Java 25 | Backend programming language |
| Spring Boot 4.1.3 | Backend application framework |
| Spring AI 2.0.3 | AI model and vector store integration |
| Spring Web | REST API development |
| Apache PDFBox | Extracting text from PDF documents |
| Maven | Dependency management and build automation |

### 🗄️ Database & AI

| Technology | Purpose |
|---|---|
| PostgreSQL | Database |
| Neon | Cloud PostgreSQL hosting |
| PGVector | Vector storage and similarity search |
| Google Gemini | AI-generated answers and summaries |
| Gemini Embedding | Converting text into vector embeddings |

### ☁️ Deployment & Tools

| Tool | Purpose |
|---|---|
| Git & GitHub | Version control and source code hosting |
| Docker | Backend containerization |
| Render | Backend deployment |
| Vercel | Frontend deployment |
| Postman | REST API testing |
| Eclipse IDE | Java backend development |
| VS Code | Frontend development |

---

## 🏗️ System Architecture

```text
                 👤 USER
                    |
                    v
          ┌────────────────────┐
          │    React Frontend  │
          │      (Vercel)      │
          └────────────────────┘
                    |
                    | Axios REST API
                    v
          ┌────────────────────┐
          │   Spring Boot      │
          │     Backend       │
          │     (Render)      │
          └────────────────────┘
                    |
          ┌─────────┼──────────┐
          |         |          |
          v         v          v
       PDFBox    Gemini     PGVector
       Extract   Embedding  Similarity
       Text      & Chat     Search
          |         |          |
          └─────────┼──────────┘
                    |
                    v
          ┌────────────────────┐
          │   Neon PostgreSQL  │
          │   Vector Storage   │
          └────────────────────┘
```

---

## 🔄 How It Works

DocuMind AI follows a **Retrieval-Augmented Generation (RAG)** workflow.

### 1️⃣ PDF Upload

- User selects and uploads a PDF document.
- React sends the PDF to the Spring Boot backend.
- Backend receives the file through a REST API.

### 2️⃣ Text Extraction

- Apache PDFBox extracts text from the uploaded PDF.
- Extracted text is divided into smaller chunks.

### 3️⃣ Embedding Generation

- Each text chunk is sent to the Google Gemini Embedding Model.
- The model converts text into numerical vectors called embeddings.

### 4️⃣ Vector Storage

- Generated embeddings and associated document information are stored in PostgreSQL.
- PGVector enables semantic similarity search.

### 5️⃣ User Question

- User asks a question about the uploaded document.
- Backend converts the question into an embedding.
- PGVector retrieves the most relevant document chunks.

### 6️⃣ AI Response

- Retrieved document content is added as context to the prompt.
- Google Gemini generates a relevant answer.
- The answer is returned to the React frontend.

### 7️⃣ Display Result

- React displays the generated answer to the user.

---

## 🧠 What is RAG?

**RAG stands for Retrieval-Augmented Generation.**

It combines two important processes:

1. **Retrieval:** Finds relevant information from stored document content.
2. **Generation:** Uses an AI language model to generate an answer using the retrieved information.

### Why RAG?

- Helps answer questions using uploaded documents.
- Avoids sending the entire document for every question.
- Provides relevant context to the AI model.
- Makes document-based question answering more efficient.

---

## 📂 Project Structure

```text
documind-ai/
│
├── backend/
│   │
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/documind/ai/
│   │       │       │
│   │       │       ├── BackendApplication.java
│   │       │       │
│   │       │       ├── controller/
│   │       │       │   ├── AiController.java
│   │       │       │   ├── DocumentController.java
│   │       │       │   ├── DocumentChatController.java
│   │       │       │   ├── DocumentSummaryController.java
│   │       │       │   ├── TestController.java
│   │       │       │   ├── EmbeddingController.java
│   │       │       │   └── DocumentSearchController.java
│   │       │       │    
│   │       │       ├── service/
│   │       │       │   ├── DocumentStorageService.java
│   │       │       │   ├── DocumentService.java
│   │       │       │   ├── DocumentSummaryervice.java
│   │       │       │   ├── EmbeddingService.java
│   │       │       │   ├── GeminiService.java
│   │       │       │   ├── TextChunk.java
│   │       │       │   ├── TextChunkingService.java
│   │       │       │   ├── DocumentChatService.java
│   │       │       │   └── DocumentSearchService.java
│   │       │       │
│   │       │       └── resources/
│   │       │           └── application.properties
│   │       │
│   │       └── ...
│   │
│   ├── pom.xml
│   └── Dockerfile
│
├── frontend/
│   │
│   ├── src/
│   │   ├── services/
│   │   │   └── api.js
│   │   │
│   │   ├── components/
│   │   │   └── DocumentChat.jsx
│   │   │
│   │   └── ...
│   │
│   ├── package.json
│   └── ...
│
└── README.md
```

---

## 🔌 API Endpoints

Base URL:

```text
/api/documents
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/documents/upload` | Upload and process PDF |
| POST | `/api/documents/summary` | Generate document summary |
| POST | `/api/documents/chat` | Ask questions about PDF |
| POST | `/api/documents/search` | Search relevant document content |

---

## ⚙️ Installation & Setup

### Prerequisites

Make sure the following are installed:

- Java JDK 25
- Node.js
- npm
- PostgreSQL with PGVector support, or a Neon PostgreSQL database
- Google Gemini API Key
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/documind-ai.git
```

```bash
cd documind-ai
```

### 2. Backend Setup

```bash
cd backend
```

Configure the following environment variables:

```properties
GEMINI_API_KEY=your_gemini_api_key

DATABASE_URL=

DATABASE_USERNAME=

DATABASE_PASSWORD=
```

Run the Spring Boot application:

**Windows:**

```bash
mvnw.cmd spring-boot:run
```

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

Backend local URL:

```text
http://localhost:8081
```

### 3. Frontend Setup

Open another terminal:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Create a `.env` file:

```env
VITE_API_BASE_URL=http://localhost:8081
```

Start the frontend:

```bash
npm run dev
```

Frontend local URL:

```text
http://localhost:5173
```

---

## 🔐 Environment Variables

### Backend

| Variable | Description |
|---|---|
| `GEMINI_API_KEY` | Google Gemini API key |
| `DATABASE_URL` | PostgreSQL JDBC connection URL |
| `DATABASE_USERNAME` | PostgreSQL username |
| `DATABASE_PASSWORD` | PostgreSQL password |
| `PORT` | Server port provided by hosting platform |

### Frontend

| Variable | Description |
|---|---|
| `VITE_API_BASE_URL` | Backend API base URL |

⚠️ **Security Note:** Never upload API keys, database passwords, `.env` files, or private credentials to GitHub.

---

## ☁️ Deployment

The application is deployed using the following platforms:

| Component | Platform |
|---|---|
| Frontend | Vercel |
| Backend | Render |
| Database | Neon PostgreSQL |
| Backend Container | Docker |

### Deployment Flow

```text
GitHub Repository
       |
       ├── Frontend → Vercel
       |
       └── Backend → Render
                         |
                         v
                  Neon PostgreSQL
```

---

## 🚀 Future Enhancements

- 👤 User authentication and authorization.
- 📚 Support for multiple document formats.
- 🗑️ Delete uploaded documents and associated vectors.
- 📑 Page-level source references in AI answers.
- 📊 Upload progress tracking.
- 🔒 Improved document privacy and access control.
- ⚡ Better embedding batching and rate-limit handling.
- 🧪 Automated unit and integration testing.

---

## 🎓 What I Learned

Through this project, I gained practical experience in:

- Full-stack application development.
- Java and Spring Boot REST API development.
- React frontend development.
- Connecting frontend and backend applications.
- PDF text extraction using Apache PDFBox.
- Integrating Google Gemini AI models.
- Understanding embeddings and vector databases.
- Implementing a Retrieval-Augmented Generation workflow.
- PostgreSQL and PGVector integration.
- Docker-based backend deployment.
- Deploying applications using Render and Vercel.
- Managing environment variables and cloud configurations.

---

## 👨‍💻 Author

**Durga Prasad**

Java Full Stack Developer | AI Application Development

- GitHub: https://github.com/MrPrasad08
- LinkedIn: www.linkedin.com/in/machha-durga-prasad-677a72352

---

<p align="center">
  ⭐ If you find this project interesting, consider giving it a star!
</p>

<p align="center">
  <b>Built with Java, React, Spring Boot & Google Gemini ❤️</b>
</p>

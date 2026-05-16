# 📰 Agentic News

Agentic News is a full-stack AI-powered news system that fetches the latest news, processes it using a Python AI service, and serves summarized insights through a Spring Boot backend with a simple frontend interface.

---

## 🚀 Features

- 🧠 AI-based news summarization using Python service  
- 📰 Fetches real-time news from external APIs  
- 🌐 REST API backend using Spring Boot  
- 🎨 Simple frontend using HTML, CSS, JavaScript  
- 🔗 Microservice-based architecture (Java + Python + Frontend)  
- ⚡ Fast communication between services  

---

## 🏗️ Architecture
Frontend (HTML/CSS/JS)
↓
Spring Boot Backend (Java)
↓
Python AI Service
↓
News API / External Sources


---

## 📁 Project Structure
agentic_news/
│
├── agentic_news/ # Spring Boot Backend
│ ├── controller/
│ ├── service/
│ ├── model/
│ ├── repository/
│ └── resources/
│ └── application.properties
│
├── ai-service/ # Python AI Service
│ └── app.py
│
├── frontend/ # Frontend UI
│ ├── index.html
│ ├── style.css
│ └── script.js
│
└── pom.xml


---

## 🛠️ Tech Stack

**Backend:** Spring Boot, Java, Maven  
**AI Service:** Python, Flask/FastAPI  
**Frontend:** HTML, CSS, JavaScript  

---

## ⚙️ Setup Instructions

### 1. Clone the Repository
bash
git clone https://github.com/ta234vi/Agentic_News.git
cd Agentic_News

2. Run Spring Boot Backend
cd agentic_news
./mvnw spring-boot:run
Backend runs at:
http://localhost:8080

3. Run Python AI Service
cd ai-service
pip install flask requests
python app.py

4. Open Frontend

Simply open:
frontend/index.html
in your browser.

🔄 Workflow
Frontend sends request to backend
Spring Boot fetches news / calls AI service
Python service processes and summarizes news
Response is returned to frontend

🚀 Future Improvements
Add authentication system
Integrate LLMs (OpenAI / Gemini)
Add categories & filters for news
Deploy backend and frontend online
Improve UI/UX design

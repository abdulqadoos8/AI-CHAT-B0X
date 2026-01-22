# 🤖 AI Chat Box - Abdul Qadoos's AI Assistant

A full-stack web application featuring an interactive AI chatbot built with **Spring Boot** (Java) backend and a modern web frontend (HTML, CSS, JavaScript).

## 📋 Features

- 💬 Real-time chat interface with smooth messaging experience
- 🤖 AI-powered responses to various topics
- 🎯 Knowledge base covering:
  - Greetings and conversational responses
  - Artificial Intelligence & Machine Learning
  - Programming Languages (Python, Java)
  - Web Development
  - Blockchain Technology
  - Cybersecurity
  - Cloud Computing
- 🔄 CORS enabled for frontend-backend communication
- 📱 Responsive design for desktop and mobile

## 🛠️ Tech Stack

### Backend
- **Java 17+**
- **Spring Boot 3.2.0**
- **Maven** (Build tool)
- **Apache Tomcat** (Embedded server)

### Frontend
- **HTML5**
- **CSS3**
- **JavaScript (Vanilla)**

## 📁 Project Structure

```
AI-CHAT-B0X/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/chatbox/
│   │   │   │   ├── ChatbotApplication.java
│   │   │   │   ├── controller/
│   │   │   │   │   └── ChatController.java
│   │   │   │   ├── service/
│   │   │   │   │   └── AIService.java
│   │   │   │   └── config/
│   │   │   │       └── RestClientConfig.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   ├── pom.xml
│   └── run.bat
├── fronted/
│   ├── index.html
│   ├── script.js
│   └── style.css
└── README.md
```

## 🚀 Quick Start

### Prerequisites
- **Java 17 or higher**
- **Maven 3.6+**
- **Node.js/npm** (Optional, for advanced frontend development)
- Modern web browser

### Backend Setup

1. Navigate to the backend directory:
   ```bash
   cd backend
   ```

2. Build the project:
   ```bash
   mvn clean package -DskipTests
   ```

3. Run the Spring Boot application:
   ```bash
   java -jar target/backend-0.0.1-SNAPSHOT.jar
   ```
   
   Or use the batch file on Windows:
   ```bash
   run.bat
   ```

   The server will start on `http://localhost:8080`

### Frontend Setup

1. Navigate to the frontend directory:
   ```bash
   cd fronted
   ```

2. Open `index.html` in your web browser:
   ```bash
   # On Windows
   start index.html
   
   # On macOS
   open index.html
   
   # On Linux
   xdg-open index.html
   ```

   Or serve it locally using Python:
   ```bash
   python -m http.server 3000
   # Then visit http://localhost:3000
   ```

## 🔌 API Endpoints

### Chat Endpoint
- **URL**: `/chat`
- **Method**: `POST`
- **Content-Type**: `application/json`
- **Request Body**: 
  ```json
  "Your message here"
  ```
- **Response**: 
  ```
  "AI response message"
  ```

**Example using cURL:**
```bash
curl -X POST http://localhost:8080/chat \
  -H "Content-Type: application/json" \
  -d '"Hello, how are you?"'
```

## 💡 Example Questions

Try asking the bot:
- "Hi, how are you?"
- "What is Python?"
- "Tell me about machine learning"
- "Explain blockchain"
- "What is cybersecurity?"
- "Tell me about cloud computing"
- "Who are you?"
- "Goodbye"

## 📝 Configuration

### Backend Configuration
Edit `backend/src/main/resources/application.properties`:
```properties
server.port=8080
server.address=0.0.0.0
server.servlet.context-path=/
```

## 🧪 Testing

Run tests (if available):
```bash
mvn test
```

## 📦 Build & Deployment

### Build WAR/JAR
```bash
mvn clean package
```

The built JAR will be available at:
```
target/backend-0.0.1-SNAPSHOT.jar
```

## 🔐 Security Considerations

- CORS is enabled for all origins (`*`) - Consider restricting this in production
- Input validation is implemented
- HTML escaping is applied to user messages

## 🐛 Troubleshooting

### "Failed to fetch" Error
- Ensure the backend server is running on port 8080
- Check if port 8080 is already in use
- Verify CORS configuration

### Backend won't start
- Ensure Java 17+ is installed: `java -version`
- Check if Maven is installed: `mvn -version`
- Try cleaning and rebuilding: `mvn clean install`

### Frontend not responding
- Refresh the browser
- Clear browser cache
- Check console for JavaScript errors (F12)

## 📚 Future Enhancements

- [ ] Integration with real AI APIs (OpenAI, Hugging Face)
- [ ] User authentication and session management
- [ ] Chat history persistence
- [ ] Database integration
- [ ] Advanced NLP capabilities
- [ ] Multi-language support
- [ ] Voice input/output
- [ ] Mobile app version

## 👨‍💻 Author
**Abdul Qadoos**

## 📄 License
This project is open source and available under the MIT License.

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📞 Support

For issues and questions, please create an issue on the repository.

---

**Happy Coding! 🚀**

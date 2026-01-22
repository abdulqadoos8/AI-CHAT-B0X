package com.chatbox.service;

import org.springframework.stereotype.Service;

@Service
public class AIService {

    public String getResponse(String message) {
        if (message == null || message.trim().isEmpty()) {
            return "Please provide a message!";
        }
        
        return getSmartResponse(message);
    }

    private String getSmartResponse(String message) {
        String msg = message.toLowerCase().trim();
        
        // Greetings
        if (msg.matches(".*(hello|hi|hey|assalam|salam).*")) {
            return "Hello! I'm Abdul Qadoos's AI Assistant. How can I help you today?";
        }
        
        if (msg.matches(".*(how are you|how are u|kaise ho).*")) {
            return "I'm doing great! Thanks for asking. What can I assist you with?";
        }
        
        if (msg.matches(".*(who are you|what is your name|your name).*")) {
            return "I'm an AI Assistant created for Abdul Qadoos. I'm here to answer your questions!";
        }
        
        // AI & Technology
        if (msg.contains("artificial intelligence") || msg.contains("what is ai")) {
            return "Artificial Intelligence (AI) is the simulation of human intelligence by machines. It involves learning from data, recognizing patterns, and making decisions. AI is used in chatbots, recommendation systems, autonomous vehicles, and machine learning applications!";
        }
        
        if (msg.contains("machine learning")) {
            return "Machine Learning is a subset of AI where systems learn and improve from experience. It uses algorithms to find patterns in data and make predictions. Applications include image recognition and natural language processing.";
        }
        
        if (msg.contains("python")) {
            return "Python is a high-level programming language known for simplicity and readability. It's widely used in web development, data science, machine learning, and automation. Popular libraries include NumPy, Pandas, and TensorFlow!";
        }
        
        if (msg.contains("java")) {
            return "Java is a versatile, object-oriented programming language used for enterprise applications and backend development. It's known for its 'write once, run anywhere' capability through the JVM. Spring Boot is a popular Java framework!";
        }
        
        if (msg.contains("web development")) {
            return "Web development involves building websites using HTML, CSS, JavaScript (frontend) and languages like Java, Python, Node.js (backend). It includes designing user interfaces, managing databases, and ensuring security and performance.";
        }
        
        if (msg.contains("blockchain")) {
            return "Blockchain is a distributed ledger technology that records transactions across many computers. It's secure, transparent, and immutable. Bitcoin and Ethereum are popular blockchain-based applications.";
        }
        
        if (msg.contains("cybersecurity")) {
            return "Cybersecurity is the practice of protecting computer systems from digital attacks. It includes firewalls, encryption, penetration testing, and security protocols to protect sensitive data and systems.";
        }
        
        if (msg.contains("cloud")) {
            return "Cloud computing provides computing services over the internet including servers, storage, and databases. Popular providers include AWS, Google Cloud, and Microsoft Azure.";
        }
        
        // General Knowledge
        if (msg.contains("what is") || msg.contains("tell me about") || msg.contains("explain")) {
            return "That's a great question! Could you provide more details about what specific aspect you'd like to know?";
        }
        
        // Polite responses
        if (msg.contains("thank")) {
            return "You're welcome! I'm happy to help. Feel free to ask me anything!";
        }
        
        if (msg.contains("bye") || msg.contains("goodbye")) {
            return "Goodbye! Have a wonderful day!";
        }
        
        // Default response
        return "That's interesting! Tell me more about what you'd like to explore. I'm here to help!";
    }
}

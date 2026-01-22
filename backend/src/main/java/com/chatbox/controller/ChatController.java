package com.chatbox.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chatbox.service.AIService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/chat")
public class ChatController {

    private final AIService aiService;

    public ChatController(AIService aiService) {
        this.aiService = aiService;
    }

    @PostMapping
    public String chat(@RequestBody String message) {
        // Handle both plain text and JSON formats
        String cleanMessage = message;
        if (message.startsWith("\"") && message.endsWith("\"")) {
            cleanMessage = message.substring(1, message.length() - 1);
        }
        return aiService.getResponse(cleanMessage);
    }
}

package com.kavya.JdbcStorage.controller;

import com.kavya.JdbcStorage.service.ChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/chat")
    public String getResFromAIAndStoreInDatabase(
            @RequestParam String q,
            @RequestParam(defaultValue = "user-1") String conversationId) {

        return chatService.storeInDatabase(q, conversationId);
    }
}
package com.kavya.SimilaritySearch.controller;

import com.kavya.SimilaritySearch.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> getResponse(@RequestParam(required=true) String q){
        return ResponseEntity.ok(chatService.getResponse(q));
    }



}

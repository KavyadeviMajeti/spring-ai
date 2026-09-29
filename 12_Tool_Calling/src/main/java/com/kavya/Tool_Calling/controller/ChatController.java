package com.kavya.Tool_Calling.controller;

import com.kavya.Tool_Calling.service.ChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {


    private ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService=chatService;
    }
    //Tools are of 2 types
    //1. Informational Tools : Used to retrive Information
    @GetMapping("/dateAndTime")
    public ResponseEntity<String> getResponse(@RequestParam String q){
        String content = chatService.getResponse(q);
        return ResponseEntity.ok(content);
    }
}

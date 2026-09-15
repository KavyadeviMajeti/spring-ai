package com.kavya.Advisors.controller;

import com.kavya.Advisors.service.ChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/advisors")
    public String getResponse(){
        return chatService.getResponse();
    }

    @GetMapping("/CustomAdvisors")
    public String response(){
        return chatService.getCustomAdvisorResponse();
    }




}

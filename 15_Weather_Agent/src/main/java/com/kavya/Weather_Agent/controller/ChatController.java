package com.kavya.Weather_Agent.controller;

import com.kavya.Weather_Agent.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatController {

    @Autowired
    private ChatService chatService;


    @GetMapping
    public String weatherInfo( @RequestParam String q){
        return chatService.weatherInfo(q);
    }



}

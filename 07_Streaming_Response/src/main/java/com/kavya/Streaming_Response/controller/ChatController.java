package com.kavya.Streaming_Response.controller;

import com.kavya.Streaming_Response.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ChatController {

    @Autowired
    ChatService chatService;

    @GetMapping("/chat")
    public String chatResponse(){
        return chatService.getChatResponse();
    }

    @GetMapping("/stream-chat")
    public Flux<String> streamChatResponse(){
        return chatService.getStreamChatResponse();
    }

    @GetMapping("/streamChatWithAdvisors")
    public Flux<String> streamChatAdvisorResponse(){
        return chatService.getStreamChatAdvisorResponse();
    }



}

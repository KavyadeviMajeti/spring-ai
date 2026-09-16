package com.kavya.ChatMemory.controller;

import com.kavya.ChatMemory.service.ChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/stateless")
    public String llmMemory(@RequestParam String q){
        return chatService.llmMemory(q);
    }

    //MAKES CONTEXT AVAILBE ACROSS MULITPLE INTERACTIONS(OF SAME USER) INSTEAD OF NOTHING REMEMBERING
    //NOTE: Requests MUST BE WITH SAME CONVERSATIONID ,so that only advisor can fetch all the previous context from the chatMemory based on that converstatinonId and add it as context to present request
    //so that llm can get all the information,and answers (so context remain acroos mulitple interactions)
    //and present conversation ie system,user,assitant messages are also added to the context
    @GetMapping("/statefull")
    public String chatMemory(@RequestParam String q,@RequestParam String conversationId){
        return chatService.chatMemory(q,conversationId);
    }
}

package com.kavya.PromptTemplates.controller;

import com.kavya.PromptTemplates.service.ChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

   ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/userPromptTemplate")
    public String promptTemp1(){
        return chatService.promptTemplate();
    }

    @GetMapping("/systemPromptTemplate")
    public String promptTemp2(){
        return chatService.promptTemplate2();
    }

    @GetMapping("/prompts")
    public String promptTemp3(){
        return chatService.promptTemplate3();
    }

    @GetMapping("/promptTemplateFromeResource")
    public String promptTemp4(){
        return chatService.promptTemplate4();
    }

    @GetMapping("/Resource")
    public String promptTemp5(){
        return chatService.promptTemplate5();
    }

}

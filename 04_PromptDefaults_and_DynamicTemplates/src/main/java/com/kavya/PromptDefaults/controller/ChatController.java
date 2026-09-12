package com.kavya.PromptDefaults.controller;

import com.kavya.PromptDefaults.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {

    ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/public")
    public ResponseEntity<String> getResponse(@RequestParam String q){
        return ResponseEntity.ok(chatService.chat(q));

    }

    @GetMapping("/config")
    public ResponseEntity<String> aiResponse(@RequestParam String q){
        return ResponseEntity.ok(chatService.clientConfig(q));

    }
    //NOTE: vetiki as a ani cheppi Reasoning vi iccham ,so for
    //REASONING it takes lot of tokens so ,when i kept 100 tokens no ouputu returned ,bxuz for reasonging only all tokens have consumend
    //so change AIconfig ,chatClient configuration .maxTokens(5000) =>now reponse showed
    @GetMapping("/templates")
    public ResponseEntity<String> templateResponse(@RequestParam String q){

        return ResponseEntity.ok(chatService.dynamicTemplate(q));
    }

}

package com.kavya.multimodals.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private ChatClient grokChatClinet;
    private ChatClient genaiChatCient;

    ChatController(OpenAiChatModel gorkChatModel, GoogleGenAiChatModel genAiChatModel){
        this.grokChatClinet=ChatClient.builder(gorkChatModel).build();
        this.genaiChatCient=ChatClient.builder(genAiChatModel).build();
    }

    @GetMapping("/chat")
    public ResponseEntity<String> getResponseFromAi(@RequestParam String q){
        var response=grokChatClinet.prompt(q).call().content();
        return ResponseEntity.ok(response);
    }


}

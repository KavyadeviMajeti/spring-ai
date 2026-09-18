package com.kavya.Audio_To_Text.controller;


import com.kavya.Audio_To_Text.service.ChatService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class ChatController {

    ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    //audio to text ,so response is in String form so return type is String

    //ila ayithe  hard coded values avuthatyi
    // public ResponseEntity<String> transcript(@Value("${classpath:sample.mp3}") Resource audio),
    // public ResponseEntity<String> transcriptWithOptions(@Value("${classpath:sample.mp3}") Resource audio){]
    //but values should be dynamci /changing
    //so use

    @PostMapping("/transcript")
    public ResponseEntity<String> transcript(@RequestParam("audioFile") MultipartFile audioFile){
        String responseText =chatService.transcript(audioFile.getResource());//.getResource=>converting MulitparFile type to Resource type
        return  ResponseEntity.ok(responseText);
    }

    @PostMapping("/transcriptWithOptions")
    public ResponseEntity<String> transcriptWithOptions(@RequestParam("audioFile") MultipartFile audioFile){
        return  ResponseEntity.ok(chatService.transcriptWithOptions(audioFile.getResource()));
    }



}

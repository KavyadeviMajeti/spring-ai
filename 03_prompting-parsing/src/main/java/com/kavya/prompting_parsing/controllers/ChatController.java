package com.kavya.prompting_parsing.controllers;

import com.kavya.prompting_parsing.service.ChatService;
import com.kavya.prompting_parsing.service.ChatServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyEmitter;

@RestController
@RequestMapping("/api")
public class ChatController {


    ChatServiceImpl chatServiceImpl;

    public ChatController(ChatServiceImpl chatServiceImpl) {
        this.chatServiceImpl = chatServiceImpl;
    }

    @GetMapping("/public")
    public ResponseEntity<String> getairesponse(@RequestParam String q){
        return ResponseEntity.ok(chatServiceImpl.chat(q));
    }

}

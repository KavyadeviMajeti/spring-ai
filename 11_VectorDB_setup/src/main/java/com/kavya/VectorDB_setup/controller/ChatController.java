package com.kavya.VectorDB_setup.controller;

import com.kavya.VectorDB_setup.helper.Helper;
import com.kavya.VectorDB_setup.service.ChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {
    ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/save")
    public String saveDat(){
        chatService.saveData(Helper.getData());
        return "Data stored in vector Database successfully";
    }

}

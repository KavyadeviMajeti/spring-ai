package com.kavya.Tool_Calling.service;

import com.kavya.Tool_Calling.tools.SimpleDateTimeTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@Service
public class ChatService {


    private ChatClient chatClient;



    public ChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }


    //chatMethod -> getResponse form LLM model
    //chatClient ->Client for calling LLM model
    //tool description : chatbot for tool calling
    public String getResponse(String q) {
        return chatClient
                .prompt(q)
                .tools(new SimpleDateTimeTool()) //Adding Tool To ChatClient
                .advisors(new SimpleLoggerAdvisor())
                .call()
                .content();
    }
}



package com.kavya.JdbcStorage.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(
            ChatClient.Builder builder,
            MessageChatMemoryAdvisor memoryAdvisor) {

        this.chatClient = builder
                .defaultAdvisors(memoryAdvisor)
                .build();
    }

    public String storeInDatabase(String q, String conversationId) {

        return chatClient.prompt()
                .user(q)
                .advisors(advisor -> advisor
                        .param(
                                ChatMemory.CONVERSATION_ID,
                                conversationId
                        )
                )
                .call()
                .content();
    }
}
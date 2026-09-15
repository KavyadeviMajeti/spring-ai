package com.kavya.Streaming_Response.service;

import com.kavya.Streaming_Response.advisor.StreamingAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatService {

    ChatClient chatClient;

    public ChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String getChatResponse() {
        return chatClient.prompt()
                .user("explain about Operating System")
                .call()
                .content();
    }

    public Flux<String> getStreamChatResponse() {
        return chatClient.prompt()
                .user("Explain Operating System in 25 lines")
                .stream()
                .content();
    }

    //Configured Advisors locally ,so that only this chatClient request to the AI model is intercepted
    //and we can see the diff b/w with Advisors and wihtout Advisors
    public Flux<String> getStreamChatAdvisorResponse() {
        return chatClient.prompt()
                .user("Explain Operating System in 25 lines")
                .advisors(new StreamingAdvisor())
                .stream()
                .content();
    }
}

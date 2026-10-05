package com.kavya.SimilaritySearch.Config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AiConfig {

    private Logger logger= LoggerFactory.getLogger(AiConfig.class);

    @Bean
    public ChatMemory chatMemory(){
        InMemoryChatMemoryRepository inMemoryChatMemoryRepository=new InMemoryChatMemoryRepository();
        return MessageWindowChatMemory.builder()
                .maxMessages(10)
                .chatMemoryRepository(inMemoryChatMemoryRepository)
                .build();
    }


    @Bean
    public ChatClient chatClient(ChatClient.Builder builder,ChatMemory chatMemory){
        MessageChatMemoryAdvisor messageChatMemoryAdvisor=MessageChatMemoryAdvisor.builder(chatMemory).build();

        return builder
                .defaultAdvisors(new SimpleLoggerAdvisor(),new SafeGuardAdvisor(List.of("Like")))
                .defaultOptions(OpenAiChatOptions.builder()
                        .model("qwen/qwen3.8-27b")
                        .temperature(0.3)
                        .maxTokens(200)
                        )

                .build();

    }

}

package com.kavya.PromptDefaults.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    public ChatClient chatClientConfig(ChatClient.Builder builder) {
        return  builder
                .defaultOptions(
                        OpenAiChatOptions.builder()
                                .model("openai/gpt-oss-20b")
                                .temperature(0.7)
                                .maxTokens(5000)  //HERE no build() becux defaulOptions method is expecting chatOption.Builder bean not ChatOptions
                )
                .build();
    }
}

package com.kavya.Weather_Agent.service;

import com.kavya.Weather_Agent.tool.WeatherTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private ChatClient chatClient;
    private WeatherTool weatherTool;

    public ChatService(ChatClient chatClient, WeatherTool weatherTool) {
        this.chatClient = chatClient;
        this.weatherTool = weatherTool;
    }

    public String weatherInfo(String q) {
        return chatClient.prompt()
                .system("""
                        You are a helpful weather assistant.
                        Answer weather questions clearly and naturally.
                        When a question requires current weather information,
                        use the available weather tool.
                        Do not invent current weather data.
                        If the user has not provided a city, ask them to
                        specify one.
                        """)
                .user(q)
                .advisors(new SimpleLoggerAdvisor())
              .tools(weatherTool) //weatheTool is already object,so no need new,no need of loggerAdvisor()
                .call()
                .content();
    }
}

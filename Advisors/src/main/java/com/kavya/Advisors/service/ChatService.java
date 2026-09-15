package com.kavya.Advisors.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    ChatClient chatClient;

    public ChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String getResponse() {
//        return "This is the Response."; //There is no ChatClient involved, so SimpleLoggerAdvisor has nothing to intercept.so no logs printed

        return chatClient.prompt()
                .user("Explain  AI")
                .call()
                .content();

        //now chatClient.prompt() ->user("Explain about AI")->.call() --->SimpleLoggerAdvisor ->DEBUG request log->AI model- -> DEBUG response log->.content()->return String
        //.call() goes through the ChatClient processing/advisor chain,
        //if there are advisors,they are executed/invoked ,one after one
        //if no advisors,call happen to AI model and return response
    }

    public String getCustomAdvisorResponse() {
        return chatClient.prompt()
                .user("Explain  AI")
                .call()
                .content();


    }
}

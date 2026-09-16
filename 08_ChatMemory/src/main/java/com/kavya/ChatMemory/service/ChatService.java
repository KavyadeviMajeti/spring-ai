package com.kavya.ChatMemory.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    ChatClient chatClient;
    public ChatMemory chatMemory;

    //chatMemory(I) springAI autoconfigures the defualt implementatison class ie MessageWindwoChatMemory bean ,so that bean is autorwired , since only1 ocnsutur no need to autowired it
    public ChatService(ChatClient.Builder builder, ChatMemory chatMemory) {
        this.chatClient = builder.build();
        this.chatMemory=chatMemory;
    }

    //Every interaciton/conversation is new.But if i wnat the same contentxt(ex: my name) then it wont be possible
    public String llmMemory(String q) {
        return chatClient.prompt()
                .user(q)
                .call()
                .content();
    }



    //same context can be used acreoos mulitple interactiosn (ie name kavya) using chatMemory and chatMemoryRepository
    //MessageWindowChatMemormoryAdvisor is the default implemetation class baseChatAdviosr
    //InMemoryChatMemoryRepository is the implementation class of chatMemoryRepository stores using concurrentHashMa
    public String chatMemory(String q,String conversationId) {
        //since MessageWindwoChatAdvisor has private constructor,we can't create object using new for it outside the class
        //we use builder method()
        //chatMMemory ->stores inMemoryChatReposproitoyr

        System.out.println("Converstaion Id :"+conversationId);
        MessageChatMemoryAdvisor messageChatMemoryAdvisor=MessageChatMemoryAdvisor.builder(chatMemory).build();

        return chatClient.prompt()
                .advisors(messageChatMemoryAdvisor,new SimpleLoggerAdvisor())
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .user(q)
                .call()
                .content();



    }





}

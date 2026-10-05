package com.kavya.SimilaritySearch.service;

import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    private Logger logger= LoggerFactory.getLogger(ChatService.class);

    ChatClient chatClient;
    ChatMemory chatMemory;

    VectorStore vectorStore;

    @Value("classpath:/prompts/system-message.st")
    Resource systemMessage;
    @Value("classpath:/prompts/user-message.st")
    Resource userMessage;

    public ChatService(ChatClient chatClient,ChatMemory chatMemory,VectorStore vectorStore) {
        this.chatClient = chatClient;
        this.chatMemory=chatMemory;
        this.vectorStore=vectorStore;
    }

    public String getResponse(String q ) {

        //1.Load data from the vector databases

        //so it searches in vectore store(ie Maria DB) based on (or) according to this searchRequest
        //Diff b/w search using SearchRequest & query?
        //SearchRequest -> Class containing properites ->so using this we can tell , HOW TO SEARCH ani
        //in can we dont want to give any properties to search ,then only fro the query String creating a searchRequest object is not Goot
        //so we can do similaritySearch in vectorDatabase using  QueryString also
        //ctrl+click on each method ,to know about each thing
        SearchRequest sr = SearchRequest.builder()
                .topK(5)
                .query(q)
                .build();
        List<Document> documents = vectorStore.similaritySearch(sr);
       // List<String> list = documents.stream().map(item -> item.getText()).toList();
        //with Method Reference
        List<String> documentList = documents.stream().map(Document::getText).toList();
        String contextData=String.join(", ",documentList);

        logger.info("Context data: {}",contextData);


        //2. similar result user query



        //pass in context

        return chatClient.prompt()
//            .advisors(advisorSpec -> advisorSpec.param(chatMemory.CONVERSATION_ID,conversationId))
                .system(promptSystemSpec -> promptSystemSpec.text(systemMessage).param("documents",contextData))
                //contextData lo quesry ni base chesukoni database nunhi techhina info untadhi kada ,Add related documents ni we are giving to AI Model /LLM  ,based on this related data context LLM answers the question
                .user(promptUserSpec -> promptUserSpec.text(userMessage).param("query",q))
                .call()
                .content();






    }
}

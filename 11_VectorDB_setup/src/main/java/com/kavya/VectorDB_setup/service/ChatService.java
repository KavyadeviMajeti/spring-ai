package com.kavya.VectorDB_setup.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatService {

    Logger logger=LoggerFactory.getLogger(ChatService.class);


    private ChatClient chatClient;

    //Ctrl+click on Vector Store and goto that class, Read and understand everything about VectorStore class
    private VectorStore vectorStore; //this bean is available duo spring auto configuration by depencdiexes mentioned


    public ChatService(ChatClient.Builder builder,VectorStore vectorStore) {
        this.chatClient = builder.build();
        this.vectorStore=vectorStore;
    }

    public void saveData(List<String> list){

        logger.info("start saving data to database");

        //1.Converting List<String>into List<Documents
       List<Document> documentList= list.stream().map(item->new Document(item)).collect(Collectors.toList());
        //2. adding docuemnts to vectorStore
        this.vectorStore.add(documentList);

        logger.info("saved data to database");
    }






}

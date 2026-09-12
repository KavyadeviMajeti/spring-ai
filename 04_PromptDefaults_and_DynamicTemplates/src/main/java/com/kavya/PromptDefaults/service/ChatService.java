package com.kavya.PromptDefaults.service;

import com.kavya.PromptDefaults.config.AiConfig;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    ChatClient chatClient;

    //2. Configuring ChatClient.Builder 's ChatOptions
    //(Ctrl+click) Builder clas of ChatClient we can see many otpions wiht defual we can configure them
    //defaultOptions is used to configure the chatOptions

    //chatOptions is a interface
    //ctrl+Alt+B on the interface name to see its implementation classes
    //since we are using grok suports Open ai chat model we use OpenAiChatOptions class
    //it has builder and
    //defualtOprions requries chatOptions.Builder bean not ChatOptions bean ,no dont wirte build() for them
    // kept the code in AIconfig and used the chatClient here

    public ChatService(ChatClient chatClient) {
        this.chatClient =chatClient;
    }

    public String chat(String query){

        //1.
        //Prompt class(ctrl+clikc on it  we will go to that class) we can seee options to create a PromptClasssobject
        //One of it is Prompt(query,chatOptions)
        //Normal ga application.proporties lo spring.ai.model.chat.model/.maxtokens/.temperature isthe they are glbal level ,entire modal ki chatoptions set avuthatyi
        //alakakunda prompt specific chatoptions ivvalante use Prompt class
        //ChatOptions(ctrl+click) navigate to that class/interface
        //since it is a interface , ctl+Alt+B on it will give all the implementation class options for it
        //sinc openai/grok comes under openai chatModal we used  OPENAICHATOPTIONS
        //check the class whether it has builder() method or not
        //if present we can construct it using the builder() . each propty/variable value set and finally build() ie retun that option

        Prompt prompt1=new Prompt(query, OpenAiChatOptions.builder()
                .model("groq/compound")
                .temperature(0.3)
                .maxTokens(100)
                .build()
        );
        var response=chatClient
                .prompt(prompt1)
                .call()
                .content();
        return response;


    };


    public String clientConfig(String query){
        var response =chatClient
                .prompt(query)
                .call()
                .content();
        return response;
    }

//    public String dynamicTemplate(String query) {
////        String queryStr="AS an expert in coding and programming.Always write program in java .Now reply for this query:"+query;
//        //instead of thsi concatenation of string and variable, we use dynamic templates
//
//       String queryStr= "AS an expert in coding and programming.Always write program in java .Now reply for this query: {query}";
//
//        var response=chatClient
//                .prompt()
//                .user(u->u.text(queryStr).param("query",query))
//                .call()
//                .content();
//        return response;
//    }

public String dynamicTemplate(String query) {

    System.out.println("1. Method entered");
    System.out.println("Query = [" + query + "]");

    String queryStr =
            "As an expert in coding and programming. "
                    + "Always write programs in Java. "
                    + "Now reply for this query: {query}";

    System.out.println("2. Template = [" + queryStr + "]");

    var callResponse = chatClient
            .prompt()
            .user(u -> u
                    .text(queryStr)
                    .param("query", query))
            .call();

    System.out.println("3. call() completed");

    var chatResponse = callResponse.chatResponse();

    System.out.println("4. ChatResponse = " + chatResponse);

    if (chatResponse != null) {
        System.out.println("5. ChatResponse = " + chatResponse);
        System.out.println("6. Result = " + chatResponse.getResult());
    }

    String content = callResponse.content();

    System.out.println("7. Content = [" + content + "]");

    return content;
}



}

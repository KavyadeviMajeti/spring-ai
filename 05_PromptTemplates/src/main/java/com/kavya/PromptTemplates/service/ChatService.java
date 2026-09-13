package com.kavya.PromptTemplates.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ChatService {
    //NOTE:
    //1.PromptTemplate ->to create UserPrompt
    //2.SystemPromptTemplate->to create SystemPrompt
    //3. render()->returns String type
    //4. createMessage()->returns Message type


    ChatClient chatClient;

    public ChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    //way1
    public String promptTemplate(){

        //1.Created template
        PromptTemplate strTemplate= PromptTemplate.builder().template("what is {techName}?Tell me an example of {exampleName}").build();

        //2.Rendering the Template gives Message
        String renderedMessage = strTemplate.render(Map.of(
                "techName","Spring",
                "exampleName","SpringBoot"
        ));

        //3.Creating Prompt from the Message
        Prompt prompt=new Prompt(renderedMessage);

        //4.Passing Prompt to chatClient ant getting response form model in String form(by using content())
        var content=this.chatClient.prompt(prompt).call().content();

        //returning the string response
        return content;

    }

    //way2
    public String promptTemplate2() {

        //1.createing systemmessageTemplate using SystemPromptTemplate
        SystemPromptTemplate systemPromptTemplate = SystemPromptTemplate.builder()
                .template("You are coding help assistant.You are an expert in coding")
                .build();
        //2.creating message from template using createMessage
        Message systemMessage = systemPromptTemplate.createMessage();

        //3.creating userPrompTemplage using PromptTempate
        PromptTemplate userPromptTemplate=PromptTemplate.builder()
                .template("What is {techName} ? tell me also about {techexample}").build();
        //4.creating userMessage form PromptTemplate
        Message userMessage = userPromptTemplate.createMessage(Map.of(
                "techName", "SpringBoot",
                "techexample", "Spring exception"
        ));

//        List<Message> list=new ArrayList<>(systemMessage,userMessage); ->wrong (Becux no such constructor exsiist)
        List<Message> list=new ArrayList<>();
        list.add(systemMessage);
        list.add(userMessage);
        Prompt prompt=new Prompt(list);
        return chatClient.prompt(prompt).call().content();





    }

    //way3
    public String promptTemplate3() {

        return chatClient.prompt()
                .system("You are coding help assistant.You are an expert in coding")
                .user(user->user.text("What is {techName} ? tell me also about {techexample}").param("techName","springboot").param("techexample","springBoot Interceptors"))
                .call()
                .content();
    }


    //way4. Prompts from Resources(or files ie /resources/prompts/user-message.st)
    @Value("classpath:/prompts/user-message.st")
    private Resource userMessage ; //storing the promptTemplate for user Message from the user-message.st resource/file

    @Value("classpath:/prompts/system-message.st")
    private Resource systemMessage ; //storing the promptTemplate for system Messagefrom the system-message.st resource/file


    public String promptTemplate4() {
        return chatClient
                .prompt()
                .system(system-> system.text(systemMessage))//this.varname=varname
                .user(user->user.text(this.userMessage).param("concept","springBoot Validation"))
                .call()
                .content();

    }


    //way5
    public String promptTemplate5() {
        //userMessage and systemmessage are of Resource type and PromptTemplate and SystemPromptTemplate both supports Resource type as a parameter
        //and we can create message from them
        PromptTemplate usermessage= new PromptTemplate(this.userMessage);
        SystemPromptTemplate systemmessage=new SystemPromptTemplate(this.systemMessage);

        return chatClient.prompt()
                .system(systemMessage)
                .user(userMessage)
                .call()
                .content();


    }
}

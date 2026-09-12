package com.kavya.prompting_parsing.service;

import com.kavya.prompting_parsing.entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatServiceImpl implements ChatService {

    private ChatClient chatClient;

    public ChatServiceImpl(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Override
    public String chat(String query) {

        //way1  -> http://localhost:8080/api/public?q=Explain%20Spring%20Boot
        //String response=chatClient.prompt().user(query).call().content();

        //way2
        //String response=chatClient.prompt().user(query).system("You are expert in springboot").call().content();

        //way3
//        String prompt="What is SpringBoot?";
//        Prompt prompt1=new Prompt(prompt);//using prompt class to create prompt
//        String response=chatClient.prompt(prompt1).call().content();

        //way4
//        var response=chatClient
//                .prompt(query)
//                .call()
//                .chatResponse()
//                .getResult()
//                .getOutput()
//                .getText();//assistantMessage->message given by the model


        //return response;

        //-----

        //way 5
//        var response =chatClient
//                .prompt(query)
//                .call()
//                .chatResponse()
//                .getMetadata();
//        System.out.println(response); //metadata(like defaulttokens,completion tokens,totaltokens) are printed in console
//        return "";//nothing is returned form loacla host 8080
//

        //Generally response returned is string,we can convert the returned response to structured java object ie ENTITY


        //way 6 ->print 1 Tut

//        var response =chatClient
//                .prompt(query)
//                .call()
//                .entity(Tut.class) //Normal ga object/toString ni print chesthe we get className@Hashcode ,but we overriced toString() method in Tut class to print in object form
//                        .toString();
//
//        System.out.println(response);
//
//        return "";



        //way7 ->print list of Tut
        //http://localhost:8080/api/public?q=explain%20frameworks%20in%20spring? =>list of spring frameworks like Tut object printed
        var response=chatClient
                .prompt(query)
                .call()
                .entity(new ParameterizedTypeReference<List<Tut>>() {});

        System.out.println(response);
        return "output printed in console";



    }


}

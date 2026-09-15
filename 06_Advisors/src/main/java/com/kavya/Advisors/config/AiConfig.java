package com.kavya.Advisors.config;

import com.kavya.Advisors.advisors.CustomAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AiConfig {

    //1.eKkada Advisors ni configure chesther  ,global advisors configure chesinattu
    //2. each prompt daggara raste (ie in service methods) only for that local advisors work
    //3.(ctrl+click) on SimpleLoggerAdivsor() ->goes to that class ,it implements callAdvisor and stramAdvisor
    //Why it implememts 2 interfaces?
    //CallAdvisor ->return response normally( ie at a time)
    //StreamAdvisor ->return reponse in the form of streams (ie chunk by chunk)
    //These 2 are intefaces having adivce call and advice stream methods
    //since SimpleLoggerAdvisor is an implementation class of these 2 interfaces ,so it should implement these 2 overidden methods
    //1 . adviceCall() ->metod of CallAdvisor
            //Params
            // (ctrl+ click ) ChatClinetRequest ->to know what is it ?what it has? (ie Contains the Prompt/request given to
            //(ctrl+click)callAdivsorChain ->using this we can call the next callAdvisor in chain,if there is no next advisor,then
            //(||) logRequest->debugging log of chatClientRequest [ DEBUG LEVEL SHOULD BE ENABLED IN APPLICATION.PROPRTIESIWS -> prints the request that is sended to AI MODEL
            //using callAdvisorChain ,if there is no next advisor,then call AI MODEL with that chatClientRequest and get chatClientResponse and print it
            //if there is next advisor like  SAFEGAURD ADIVSOR ->it will execute
            //logResponse ->debug log of response
            //TO ENABLE DEBUG (since log is in SimpleLoggerAdvisor.java ->belongs to the package -> package org.springframework.ai.chat.client.advisor;
            //enable debug log for that class ->so we can see the debug logs of it
            //DEBUG LOGS are enabled only when use chatClient to AI model ,for noraml string reposen is

        //(ctrl+Alt+B) on Advisors interface ->gives the implement classes of Advisor =>these are INBUILT ADVISORS

    //2. SAFEGUARD ADVISOR
            //using this we can give a list of sensitive words
            //if Prompt(either USER /SYSTEM MESSAGE) lo that senstive words unte,then Blocks AI response and returns a default FAILURE_MESSAGE ->I couldn't return reposne .... present in the  SafeGauardAdvisor class
            //once try giving prompt with sensitibe words and wihtout sensitive words
            //Note: caseinsensitivity
            //ie sensitive words ->topic  ,system/user message :Topic  =>matches =>so Fauilre resposne-.unalbe to connect



    @Bean
    public ChatClient chatClient(ChatClient.Builder builder){
        return builder
                //SimpleLoggerAdvisor(logs the request and reponse of AI model)=>  CHATCLIENT -> SIMPLE LOGGER ADVISOR LOGS->AI MODEL
                .defaultAdvisors(new CustomAdvisor(),new SimpleLoggerAdvisor(),new SafeGuardAdvisor(List.of("love")))
                .defaultSystem("Explaint about this topic")
                .defaultOptions(
                        OpenAiChatOptions.builder()
                                .maxTokens(5000)
                                .model("groq/compound")
                                .temperature(0.3)

                ).build();

    }
}

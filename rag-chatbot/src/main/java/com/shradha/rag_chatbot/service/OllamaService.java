package com.shradha.rag_chatbot.service;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class OllamaService {

   private final  ChatClient chatClient;

    public OllamaService(ChatClient.Builder builder){
        this.chatClient =builder.build();
    }

    public String generateResponse(String question){

        return chatClient.prompt()
                .user(question)
                .call()
                .content();
    }
}

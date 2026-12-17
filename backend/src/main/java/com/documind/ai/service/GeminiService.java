package com.documind.ai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private final ChatClient chatClient;

    public GeminiService(ChatClient.Builder builder) {

        this.chatClient = builder.build();

    }

    public String generateResponse(String question) {

        return chatClient.prompt()
                .user(question)
                .call()
                .content();

    }
}
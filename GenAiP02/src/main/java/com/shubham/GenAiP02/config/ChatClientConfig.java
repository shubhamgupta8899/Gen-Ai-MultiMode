package com.shubham.GenAiP02.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class ChatClientConfig {

    @Bean("openAichatClient")
    ChatClient openAiChatClient(OpenAiChatModel openAiChatModel){

        return ChatClient.create(openAiChatModel);
    }

    @Bean("geminiAichatClient")
    ChatClient geminiChatClient(GoogleGenAiChatModel googleGenAiChatModel){

        return ChatClient.create(googleGenAiChatModel);
    }

    @Bean("ollamaAichatClient")
    ChatClient ollamaAichatClient(OllamaChatModel ollamaChatModel){
        return ChatClient.create(ollamaChatModel);
    }
}

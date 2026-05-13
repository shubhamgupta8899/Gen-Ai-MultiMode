package com.shubham.GenAiP02.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MultiModelController {

    private final ChatClient openAichatClient;
    private final ChatClient geminiAichatClient;

    private final ChatClient ollamaAichatClient;
    public MultiModelController(ChatClient openAichatClient, ChatClient geminiAichatClient, ChatClient ollamaAichatClient) {
        this.openAichatClient = openAichatClient;
        this.geminiAichatClient= geminiAichatClient;
        this.ollamaAichatClient = ollamaAichatClient;
    }

    @GetMapping("/openai/chat")
    public String openAiChat(@RequestParam("msg") String msg){

        return openAichatClient.prompt(msg).call().content();
    }

    @GetMapping("/gemini/chat")
    public String geminiAiChat(@RequestParam("msg") String msg){

        return geminiAichatClient.prompt(msg).call().content();
    }

    @GetMapping("/ollama/chat")
    public String ollamaAiChat(@RequestParam("msg") String msg){

        return ollamaAichatClient.prompt(msg).call().content();
    }

}

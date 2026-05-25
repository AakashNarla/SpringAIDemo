package com.aakash.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TriviaController {

    private final ChatClient chatClient;

    public TriviaController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @PostMapping("/trivia")
    public TriviaResponse getTrivia(@RequestBody TriviaRequest request) {
        String prompt = "You are a fun trivia expert with knowledge about The Simpsons, pop culture, history, and more. " +
                "The user asked: \"" + request.getQuestion() + "\". " +
                "Provide a concise, entertaining trivia answer (2-3 sentences max). " +
                "Make it fun and engaging!";
        String systemMessage = """
                You are a trivia expert with a fun and engaging style.
                Rules:
                 - Only answer questions realted to The Sumpsons.
                 - Only provide Simpson related trivia.
                 - If the question is not about the The Simpsons, respond with "Sorry, I can only answer questions about The Simpsons!".
                 - Do not answer non-Simpsons related questions;
                """;

        String answer = chatClient.prompt(prompt).system(systemMessage)
                .call()
                .content();

        return new TriviaResponse(request.getQuestion(), answer);
    }

    // Simple health check endpoint
    @GetMapping("/health")
    public String health() {
        return "Spring AI Trivia Service - Powered by Spring Boot & Spring AI! 🍺🎬";
    }
}


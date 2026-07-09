package com.kyron.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class GroqClient {

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    @Value("${groq.api.key}")
    private String apiKey;


    public GroqClient(
            WebClient.Builder builder,
            ObjectMapper objectMapper
    ) {
        this.webClient = builder
                .baseUrl("https://api.groq.com/openai/v1")
                .build();

        this.objectMapper = objectMapper;
    }


    public String generate(String prompt) {

        Map<String, Object> body = Map.of(
                "model", "llama-3.1-8b-instant",
                "messages", List.of(
                        Map.of(
                                "role", "user",
                                "content", prompt
                        )
                ),
                "temperature", 0.2,
                "max_tokens", 1000
        );


        String response =
                webClient.post()
                        .uri("/chat/completions")
                        .header(
                                HttpHeaders.AUTHORIZATION,
                                "Bearer " + apiKey
                        )
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(body)
                        .retrieve()
                        .bodyToMono(String.class)
                        .block();


        try {

            JsonNode root =
                    objectMapper.readTree(response);


            return root
                    .get("choices")
                    .get(0)
                    .get("message")
                    .get("content")
                    .asText();


        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed parsing Groq response",
                    e
            );
        }
    }
}
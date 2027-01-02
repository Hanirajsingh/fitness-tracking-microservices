package com.fitness.aiservice.Service;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;



@Service
public class GeminiService {


    private final WebClient webClient;

    @Value("${gemini.api.url}")
    private String geminiapiurl;

    @Value("${gemini.api.key}")
    private String geminiapikey;

    public GeminiService(WebClient webClientBuilder){
        this.webClient = webClientBuilder;
    }

    public String getAnswer(String question){
        Map<String, Object> requestBody = Map.of(
                "contents", new Object[]{
                        Map.of("parts", new Object[]{
                                Map.of("text", question)
                        })
                }
        );


        String  response = webClient.post()
                .uri( geminiapiurl)
                .header("x-goog-api-key",geminiapikey)
                .header("Content-Type", "application/json")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .block();
        return response;


    }



}

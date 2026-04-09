package com.ai.research.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class QnAService {

    @Value("${nvidia.api.key:MISSING}")
    private String nvidiaApiKey;

    @Value("${gemini.api.key:MISSING}")
    private String geminiApiKey;

    private final WebClient webClient;

    public QnAService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    public String getAnswer(String question, String model) {
        if ("MISSING".equals(nvidiaApiKey)) {
            return "NVIDIA_API_KEY is not loaded from .env. Please check the project root.";
        }
        
        String nimbModel = (model != null && !model.isEmpty()) ? model : "meta/llama-3.1-8b-instruct";
        log.info("Intelligence core activation: model={}", nimbModel);

        try {
            return callNvidiaNimb(question, nimbModel);
        } catch (Exception e) {
            log.error("NVIDIA NIM Error: {}", e.getMessage(), e);
            try {
                return callGemini(question);
            } catch (Exception geminiEx) {
                log.error("Gemini Failover Error: {}", geminiEx.getMessage(), geminiEx);
                return "Critical failure: [NVIDIA: " + e.getMessage() + "] | [GEMINI: " + geminiEx.getMessage() + "]";
            }
        }
    }

    private String callNvidiaNimb(String question, String model) {
        Map<String, Object> body = Map.of(
            "model", model,
            "messages", List.of(Map.of("role", "user", "content", question)),
            "temperature", 0.5,
            "top_p", 1,
            "max_tokens", 2048
        );

        return webClient.post()
            .uri("https://integrate.api.nvidia.com/v1/chat/completions")
            .header("Authorization", "Bearer " + nvidiaApiKey.trim())
            .header("Content-Type", "application/json")
            .bodyValue(body)
            .retrieve()
            .bodyToMono(Map.class)
            .map(res -> {
                if (res != null) {
                    List<Map<String, Object>> choices = (List<Map<String, Object>>) res.get("choices");
                    if (choices != null && !choices.isEmpty()) {
                        Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                        return (String) message.get("content");
                    }
                }
                return "Received malformed response from NVIDIA.";
            })
            .block();
    }

    private String callGemini(String question) {
        Map<String, Object> body = Map.of(
            "contents", List.of(Map.of("parts", List.of(Map.of("text", question))))
        );
        return webClient.post()
            .uri("https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash-latest:generateContent?key=" + geminiApiKey.trim())
            .header("Content-Type", "application/json")
            .bodyValue(body)
            .retrieve()
            .bodyToMono(Map.class)
            .map(res -> {
                if (res != null) {
                    List<Map<String, Object>> candidates = (List<Map<String, Object>>) res.get("candidates");
                    if (candidates != null && !candidates.isEmpty()) {
                        Map<String, Object> content = (Map<String, Object>) candidates.get(0).get("content");
                        List<Map<String, Object>> parts = (List<Map<String, Object>>) content.get("parts");
                        return (String) parts.get(0).get("text");
                    }
                }
                return "Received malformed response from Gemini.";
            })
            .block();
    }
}

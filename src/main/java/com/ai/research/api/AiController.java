package com.ai.research.api;

import com.ai.research.service.QnAService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/qna")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AiController {

    private final QnAService qnAService;

    @PostMapping("/ask")
    public ResponseEntity<Map<String, Object>> askQuestion(@RequestBody Map<String, Object> payload) {
        String question = (String) payload.get("question");
        String mindMap = (String) payload.get("mindMap");
        String model = (String) payload.get("model");
        
        String fullPrompt = "Context:\n" + mindMap + "\n\nQuestion: " + question;
        String answer = qnAService.getAnswer(fullPrompt, model);
        
        // Match the frontend's expected format: candidates[0].content.parts[0].text
        Map<String, Object> response = Map.of(
            "candidates", List.of(Map.of(
                "content", Map.of(
                    "parts", List.of(Map.of("text", answer))
                )
            ))
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/synthesize")
    public ResponseEntity<Map<String, Object>> synthesize(@RequestBody Map<String, String> payload) {
        String text = payload.get("text");
        String model = payload.get("model");
        
        String prompt = "Synthesize the following research text into exactly 6-10 atomic key concepts. " +
                        "OUTPUT ONLY A JSON OBJECT with this structure: " +
                        "{ \"wiki_points\": [ { \"title\": \"...\", \"content\": \"...\" } ] }. " +
                        "Do not include any conversational text or markdown blocks like ```json. " +
                        "Text: " + text;
        
        String answer = qnAService.getAnswer(prompt, model);
        
        // Clean the answer to remove possible markdown code blocks if the LLM adds them
        String cleanAnswer = answer.replaceAll("(?s)```json\\s*(.*?)\\s*```", "$1").trim();
        
        Map<String, Object> response = Map.of(
            "candidates", List.of(Map.of(
                "content", Map.of(
                    "parts", List.of(Map.of("text", cleanAnswer))
                )
            ))
        );
        return ResponseEntity.ok(response);
    }
}

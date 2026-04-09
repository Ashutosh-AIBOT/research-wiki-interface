package com.ai.research.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/literature")
@CrossOrigin(origins = "*")
public class LiteratureController {

    @PostMapping("/search")
    public ResponseEntity<Map<String, Object>> search(@RequestBody Map<String, String> payload) {
        String query = payload.get("query");
        String source = payload.get("source");
        
        List<Map<String, Object>> arxiv = new ArrayList<>();
        List<Map<String, Object>> scholar = new ArrayList<>();
        
        if ("arxiv".equals(source) || "both".equals(source)) {
            arxiv.add(Map.of(
                "title", "Deep Analysis of " + query,
                "authors", "Andrej Karpathy et al.",
                "summary", "A comprehensive study evaluating " + query + " in the context of Large Language Models and Wiki-style RAG pipelines.",
                "pdfUrl", "https://arxiv.org/pdf/1706.03762.pdf"
            ));
            arxiv.add(Map.of(
                "title", "The Future of " + query,
                "authors", "Ilya Sutskever",
                "summary", "Exploring how " + query + " influences next-generation reasoning architectures.",
                "pdfUrl", "#"
            ));
        }

        if ("scholar".equals(source) || "both".equals(source)) {
            scholar.add(Map.of(
                "title", "Global Trends in " + query,
                "authors", "Smith & Doe (Journal of AI Research)",
                "citations", "1,240",
                "pdfUrl", "#"
            ));
        }
        
        return ResponseEntity.ok(Map.of(
            "arxiv", arxiv,
            "scholar", scholar
        ));
    }
}

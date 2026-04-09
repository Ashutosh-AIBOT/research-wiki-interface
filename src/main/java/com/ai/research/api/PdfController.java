package com.ai.research.api;

import com.ai.research.service.QnAService;
import lombok.RequiredArgsConstructor;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/pdf")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PdfController {

    private final QnAService qnAService;
    private String pdfContext = "";

    @PostMapping("/extract")
    public ResponseEntity<Map<String, String>> extractPdf(@RequestParam("file") MultipartFile file) {
        try (PDDocument document = Loader.loadPDF(file.getBytes())) {
            PDFTextStripper stripper = new PDFTextStripper();
            this.pdfContext = stripper.getText(document);
            return ResponseEntity.ok(Map.of("text", pdfContext));
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body(Map.of("error", "Failed to parse PDF: " + e.getMessage()));
        }
    }

    @PostMapping("/ask-pdf")
    public ResponseEntity<String> askPdf(@RequestBody Map<String, String> payload) {
        String question = payload.get("question");
        String fullPrompt = "Context from PDF:\n" + pdfContext + "\n\nQuestion: " + question;
        return ResponseEntity.ok(qnAService.getAnswer(fullPrompt, null));
    }

    @GetMapping("/context")
    public ResponseEntity<String> getContext() {
        return ResponseEntity.ok(pdfContext);
    }
}

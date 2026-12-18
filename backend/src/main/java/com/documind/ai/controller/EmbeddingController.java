package com.documind.ai.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.documind.ai.service.EmbeddingService;

@RestController
@RequestMapping("/api/embeddings")
@CrossOrigin(origins = { "http://localhost:5173", "https://document-mind-ai.vercel.app/" })
public class EmbeddingController {

    private final EmbeddingService embeddingService;

    public EmbeddingController(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    @PostMapping("/generate")
    public Map<String, Object> generateEmbedding(
            @RequestBody Map<String, String> request) {

        String text = request.get("text");

        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Text cannot be empty");
        }

        float[] vector = embeddingService.generateEmbedding(text);

        return Map.of(
                "dimensions", vector.length,
                "embedding", vector
        );
    }
}
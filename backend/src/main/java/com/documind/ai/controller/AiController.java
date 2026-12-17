package com.documind.ai.controller;

import com.documind.ai.service.GeminiService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final GeminiService geminiService;

    public AiController(GeminiService geminiService) {

        this.geminiService = geminiService;

    }

    @PostMapping("/chat")
    public String chat(@RequestBody ChatRequest request) {

        return geminiService.generateResponse(
                request.message()
        );

    }

    public record ChatRequest(String message) {}

}
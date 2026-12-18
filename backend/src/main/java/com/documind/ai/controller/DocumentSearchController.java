package com.documind.ai.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.documind.ai.service.DocumentSearchService;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = { "http://localhost:5173", "https://document-mind-ai.vercel.app/" })
public class DocumentSearchController {

    private final DocumentSearchService documentSearchService;

    public DocumentSearchController(
            DocumentSearchService documentSearchService) {

        this.documentSearchService = documentSearchService;
    }

    @PostMapping("/search")
    public ResponseEntity<Map<String, Object>> searchDocuments(
            @RequestBody Map<String, String> request) {

        String question = request.get("question");
        String documentId = request.get("documentId");

        // Validate request
        if (question == null || question.isBlank()
                || documentId == null || documentId.isBlank()) {

            return ResponseEntity.badRequest().body(
                    Map.of("error",
                            "Question and Document ID are required")
            );
        }

        // Validate UUID format
        try {
            UUID.fromString(documentId);
        } catch (IllegalArgumentException exception) {

            return ResponseEntity.badRequest().body(
                    Map.of("error", "Invalid Document ID")
            );
        }

        // Search selected document
        List<Map<String, Object>> results =
                documentSearchService.searchDocuments(
                        question,
                        documentId
                );

        return ResponseEntity.ok(
                Map.of(
                        "documentId", documentId,
                        "question", question,
                        "totalResults", results.size(),
                        "results", results
                )
        );
    }
}
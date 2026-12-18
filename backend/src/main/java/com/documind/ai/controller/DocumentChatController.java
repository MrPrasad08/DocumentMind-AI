package com.documind.ai.controller;

import java.util.Map;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.documind.ai.service.DocumentChatService;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = { "http://localhost:5173", "https://document-mind-ai.vercel.app/" })
public class DocumentChatController {

    private final DocumentChatService documentChatService;

    public DocumentChatController(
            DocumentChatService documentChatService) {

        this.documentChatService = documentChatService;
    }

    @PostMapping("/chat")
    public ResponseEntity<Map<String, Object>> chatWithDocument(
            @RequestBody Map<String, String> request) {

        // Step 1: Get request values
        String question = request.get("question");
        String documentId = request.get("documentId");

        // Step 2: Validate input
        if (question == null || question.isBlank()
                || documentId == null || documentId.isBlank()) {

            return ResponseEntity.badRequest().body(
                    Map.of(
                            "error",
                            "Question and Document ID are required"
                    )
            );
        }

        // Step 3: Validate Document ID
        try {
            UUID.fromString(documentId);
        } catch (IllegalArgumentException exception) {

            return ResponseEntity.badRequest().body(
                    Map.of("error", "Invalid Document ID")
            );
        }

        // Step 4: Get AI answer
        String answer = documentChatService.chatWithDocument(
                question,
                documentId
        );

        // Step 5: Return response
        return ResponseEntity.ok(
                Map.of(
                        "documentId", documentId,
                        "question", question,
                        "answer", answer
                )
        );
    }
}
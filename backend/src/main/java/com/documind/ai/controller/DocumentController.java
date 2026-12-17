package com.documind.ai.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.documind.ai.service.DocumentService;
import com.documind.ai.service.DocumentStorageService;
import com.documind.ai.service.TextChunk;
import com.documind.ai.service.TextChunkingService;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "http://localhost:5173")
public class DocumentController {

    private final DocumentService documentService;
    private final TextChunkingService textChunkingService;
    private final DocumentStorageService storageService;

    public DocumentController(
            DocumentService documentService,
            TextChunkingService textChunkingService,
            DocumentStorageService storageService) {

        this.documentService = documentService;
        this.textChunkingService = textChunkingService;
        this.storageService = storageService;
    }

    @PostMapping("/upload")
    public ResponseEntity<Map<String, Object>> uploadPDF(
            @RequestParam("file") MultipartFile file)
            throws IOException {

        // Step 1: Validate PDF
    	if (file.isEmpty()
    	        || file.getOriginalFilename() == null
    	        || !file.getOriginalFilename().toLowerCase().endsWith(".pdf")
    	        || file.getSize() > 50L * 1024 * 1024) {

    	    return ResponseEntity.badRequest().body(
    	            Map.of("error", "Invalid PDF or file exceeds 50MB")
    	    );
    	}

        // Step 2: Generate unique Document ID
        String documentId = UUID.randomUUID().toString();

        // Step 3: Extract PDF text
        String extractedText = documentService.extractText(file);

        if (extractedText == null || extractedText.isBlank()) {

            return ResponseEntity.badRequest().body(
                    Map.of("error", "No readable text found in PDF")
            );
        }

        // Step 4: Split extracted text into chunks
        List<TextChunk> chunks =
                textChunkingService.splitText(extractedText);

        // Step 5: Store chunks with Document ID
        int storedChunks = storageService.storeChunks(
                chunks,
                file.getOriginalFilename(),
                documentId
        );

        // Step 6: Return upload response
        return ResponseEntity.ok(
                Map.of(
                        "message", "PDF processed successfully!",
                        "documentId", documentId,
                        "fileName", file.getOriginalFilename(),
                        "totalChunks", chunks.size(),
                        "storedChunks", storedChunks
                )
        );
    }
}
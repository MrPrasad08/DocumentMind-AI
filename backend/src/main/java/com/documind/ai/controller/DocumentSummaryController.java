package com.documind.ai.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.documind.ai.service.DocumentSummaryService;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = { "http://localhost:5173", "https://document-mind-ai.vercel.app/" })
public class DocumentSummaryController {

    private final DocumentSummaryService summaryService;

    public DocumentSummaryController(
            DocumentSummaryService summaryService) {

        this.summaryService = summaryService;
    }

    @PostMapping("/summary")
    public ResponseEntity<?> generateSummary(
            @RequestParam("file") MultipartFile file) {

        try {

            if (file.isEmpty() ||
                file.getOriginalFilename() == null ||
                !file.getOriginalFilename()
                        .toLowerCase().endsWith(".pdf")) {

                return ResponseEntity.badRequest().body(
                        Map.of("error", "Please upload a valid PDF")
                );
            }

            String summary =
                    summaryService.generateSummary(file);

            return ResponseEntity.ok(
                    Map.of("summary", summary)
            );

        } catch (Exception e) {

            return ResponseEntity.internalServerError().body(
                    Map.of("error", "Unable to generate summary")
            );
        }
    }
}
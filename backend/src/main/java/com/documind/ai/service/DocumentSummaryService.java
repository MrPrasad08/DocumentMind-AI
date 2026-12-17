package com.documind.ai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DocumentSummaryService {

    private final ChatClient chatClient;
    private final DocumentService documentService;

    public DocumentSummaryService(
            ChatClient.Builder chatClientBuilder,
            DocumentService documentService) {

        this.chatClient = chatClientBuilder.build();
        this.documentService = documentService;
    }

    public String generateSummary(MultipartFile file)
            throws Exception {

        // Step 1: Extract PDF text
        String extractedText =
                documentService.extractText(file);

        if (extractedText == null || extractedText.isBlank()) {
            throw new IllegalArgumentException(
                    "No readable text found in PDF"
            );
        }

        // Step 2: Create AI prompt
        String prompt = """
                You are DocuMind AI, a document summarization assistant.

                Summarize the following PDF document.

                Follow these instructions:

                1. Identify the main topic.
                2. Explain the important points.
                3. Organize the summary using headings.
                4. Use simple and understandable language.
                5. Do not invent information.
                6. Include important details from the document.
                7. Clearly mention if any information is missing.

                If the document contains health, diet or exercise
                recommendations, describe them neutrally as content
                from the document. Do not present restrictive
                dieting or weight-loss instructions as advice.

                DOCUMENT TEXT:

                %s

                SUMMARY:
                """.formatted(extractedText);

        // Step 3: Generate summary using Gemini
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
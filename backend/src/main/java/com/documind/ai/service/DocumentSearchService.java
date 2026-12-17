package com.documind.ai.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
public class DocumentSearchService {

    private final VectorStore vectorStore;

    public DocumentSearchService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public List<Map<String, Object>> searchDocuments(
            String question,
            String documentId) {

        // Search only inside the selected PDF
        SearchRequest searchRequest = SearchRequest.builder()
                .query(question)
                .topK(5)
                .filterExpression("documentId == '" + documentId + "'")
                .build();

        // Perform similarity search
        List<Document> results =
                vectorStore.similaritySearch(searchRequest);

        // Convert search results into response data
        return results.stream()
                .map(document -> Map.<String, Object>of(
                        "content", document.getText(),
                        "metadata", document.getMetadata()
                ))
                .collect(Collectors.toList());
    }
}
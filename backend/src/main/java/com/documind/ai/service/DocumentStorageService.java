package com.documind.ai.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
public class DocumentStorageService {

    private final VectorStore vectorStore;

    private static final int BATCH_SIZE = 10;
    private static final int MAX_RETRIES = 3;
    private static final long DELAY_MS = 10000;

    public DocumentStorageService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public int storeChunks(
            List<TextChunk> chunks,
            String fileName,
            String documentId) {

        List<Document> documents = new ArrayList<>();

        for (TextChunk chunk : chunks) {

            Map<String, Object> metadata = new HashMap<>();

            metadata.put("documentId", documentId);
            metadata.put("fileName", fileName);
            metadata.put("chunkNumber", chunk.getChunkNumber());

            Document document = new Document(
                    chunk.getContent(),
                    metadata
            );

            documents.add(document);
        }

        int totalStored = 0;

        for (int i = 0; i < documents.size(); i += BATCH_SIZE) {

            int end = Math.min(i + BATCH_SIZE, documents.size());

            List<Document> batch = documents.subList(i, end);

            addBatchWithRetry(batch);

            totalStored += batch.size();

            System.out.println(
                    "Stored " + totalStored +
                    " / " + documents.size() + " chunks"
            );

            if (end < documents.size()) {
                sleep(DELAY_MS);
            }
        }

        return totalStored;
    }

    private void addBatchWithRetry(List<Document> batch) {

        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {

            try {

                vectorStore.add(batch);

                return;

            } catch (RuntimeException e) {

                if (!isRateLimitError(e) || attempt == MAX_RETRIES) {
                    throw e;
                }

                long retryDelay = 15000L * attempt;

                System.out.println(
                        "Gemini rate limit reached. Retry " +
                        attempt + " of " + MAX_RETRIES +
                        " after " + retryDelay / 1000 + " seconds."
                );

                sleep(retryDelay);
            }
        }
    }

    private boolean isRateLimitError(Throwable error) {

        Throwable current = error;

        while (current != null) {

            String message = current.getMessage();

            if (message != null) {

                String lowerMessage = message.toLowerCase();

                if (lowerMessage.contains("429")
                        || lowerMessage.contains("rate limit")
                        || lowerMessage.contains("quota exceeded")) {

                    return true;
                }
            }

            current = current.getCause();
        }

        return false;
    }

    private void sleep(long milliseconds) {

        try {

            Thread.sleep(milliseconds);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new IllegalStateException(
                    "Document processing interrupted", e
            );
        }
    }
}
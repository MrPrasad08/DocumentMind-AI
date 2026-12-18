package com.documind.ai.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TextChunkingService {

    private static final int CHUNK_SIZE = 2000;
    private static final int OVERLAP = 200;

    public List<TextChunk> splitText(String text) {

        List<TextChunk> chunks = new ArrayList<>();

        if (text == null || text.isBlank()) {
            return chunks;
        }

        int start = 0;
        int chunkNumber = 1;

        while (start < text.length()) {

            int end = Math.min(start + CHUNK_SIZE, text.length());

            String content = text.substring(start, end);

            chunks.add(new TextChunk(chunkNumber, content));

            chunkNumber++;

            if (end == text.length()) {
                break;
            }

            start = end - OVERLAP;
        }

        return chunks;
    }
}
package com.documind.ai.service;

public class TextChunk {

    private int chunkNumber;
    private String content;

    public TextChunk(int chunkNumber, String content) {
        this.chunkNumber = chunkNumber;
        this.content = content;
    }

    public int getChunkNumber() {
        return chunkNumber;
    }

    public String getContent() {
        return content;
    }
}
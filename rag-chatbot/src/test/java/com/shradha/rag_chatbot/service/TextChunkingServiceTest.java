
package com.shradha.rag_chatbot.service;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TextChunkingServiceTest {

    private final TextChunkingService chunkingService =
            new TextChunkingService();

    @Test
    void shouldSplitTextIntoChunksWithOverlap() {

        String text = "A".repeat(2500);

        List<String> chunks =
                chunkingService.splitIntoChunks(text);

        assertEquals(3, chunks.size());

        assertEquals(1000, chunks.get(0).length());
        assertEquals(1000, chunks.get(1).length());
        assertEquals(900, chunks.get(2).length());

        // Verify 200 characters overlap
        assertEquals(
                chunks.get(0).substring(800),
                chunks.get(1).substring(0, 200)
        );
    }

    @Test
    void shouldReturnEmptyListForBlankText() {

        List<String> chunks =
                chunkingService.splitIntoChunks(" ");

        assertTrue(chunks.isEmpty());
    }
}

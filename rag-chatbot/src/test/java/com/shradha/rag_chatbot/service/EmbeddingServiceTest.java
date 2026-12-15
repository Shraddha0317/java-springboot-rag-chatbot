
package com.shradha.rag_chatbot.service;

import org.junit.jupiter.api.Test;
import org.springframework.ai.embedding.EmbeddingModel;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmbeddingServiceTest {

    @Test
    void shouldGenerateEmbeddingSuccessfully() {


        EmbeddingModel embeddingModel =
                mock(EmbeddingModel.class);

        float[] expectedVector = {0.12f, 0.34f, 0.56f};

        when(embeddingModel.embed("Java"))
                .thenReturn(expectedVector);

        EmbeddingService embeddingService =
                new EmbeddingService(embeddingModel);


        float[] actualVector =
                embeddingService.generateEmbedding("Java");

        assertNotNull(actualVector);
        assertEquals(3, actualVector.length);
        assertArrayEquals(expectedVector, actualVector);

        verify(embeddingModel, times(1))
                .embed("Java");
    }
}

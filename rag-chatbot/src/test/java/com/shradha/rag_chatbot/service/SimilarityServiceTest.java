
package com.shradha.rag_chatbot.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class SimilarityServiceTest {

    @Test
    void shouldReturnOneForIdenticalVectors() {

        EmbeddingService embeddingService =
                mock(EmbeddingService.class);

        when(embeddingService.generateEmbedding("Java"))
                .thenReturn(new float[]{1, 2});

        when(embeddingService.generateEmbedding("Java Backend"))
                .thenReturn(new float[]{1, 2});

        SimilarityService similarityService =
                new SimilarityService(embeddingService);

        double result = similarityService.calculateCosineSimilarity(
                "Java", "Java Backend"
        );

        assertEquals(1.0, result, 0.0001);
    }

    @Test
    void shouldReturnZeroForOrthogonalVectors() {

        EmbeddingService embeddingService =
                mock(EmbeddingService.class);

        when(embeddingService.generateEmbedding("A"))
                .thenReturn(new float[]{1, 0});

        when(embeddingService.generateEmbedding("B"))
                .thenReturn(new float[]{0, 1});

        SimilarityService similarityService =
                new SimilarityService(embeddingService);

        double result = similarityService.calculateCosineSimilarity(
                "A", "B"
        );

        assertEquals(0.0, result, 0.0001);
    }

    @Test
    void shouldCalculateSimilarityForDifferentVectors() {

        EmbeddingService embeddingService =
                mock(EmbeddingService.class);

        when(embeddingService.generateEmbedding("A"))
                .thenReturn(new float[]{1, 2});

        when(embeddingService.generateEmbedding("B"))
                .thenReturn(new float[]{2, 1});

        SimilarityService similarityService =
                new SimilarityService(embeddingService);

        double result = similarityService.calculateCosineSimilarity(
                "A", "B"
        );

        assertEquals(0.8, result, 0.0001);
    }


    @Test
    void shouldThrowExceptionWhenVectorDimensionsDiffer() {

        EmbeddingService embeddingService =
                mock(EmbeddingService.class);

        when(embeddingService.generateEmbedding("A"))
                .thenReturn(new float[]{1, 2});

        when(embeddingService.generateEmbedding("B"))
                .thenReturn(new float[]{1, 2, 3});

        SimilarityService similarityService =
                new SimilarityService(embeddingService);

        assertThrows(IllegalArgumentException.class, () ->
                similarityService.calculateCosineSimilarity("A", "B"));
    }

    @Test
    void shouldThrowExceptionForZeroVector() {

        EmbeddingService embeddingService =
                mock(EmbeddingService.class);

        when(embeddingService.generateEmbedding("A"))
                .thenReturn(new float[]{0, 0});

        when(embeddingService.generateEmbedding("B"))
                .thenReturn(new float[]{1, 2});

        SimilarityService similarityService =
                new SimilarityService(embeddingService);

        assertThrows(IllegalArgumentException.class, () ->
                similarityService.calculateCosineSimilarity("A", "B"));
    }

    @Test
    void shouldThrowExceptionWhenEmbeddingIsNull() {

        EmbeddingService embeddingService =
                mock(EmbeddingService.class);

        when(embeddingService.generateEmbedding("A"))
                .thenReturn(null);

        when(embeddingService.generateEmbedding("B"))
                .thenReturn(new float[]{1, 2});

        SimilarityService similarityService =
                new SimilarityService(embeddingService);

        assertThrows(IllegalArgumentException.class, () ->
                similarityService.calculateCosineSimilarity("A", "B"));
    }

    @Test
    void shouldThrowExceptionWhenEmbeddingIsEmpty() {

        EmbeddingService embeddingService =
                mock(EmbeddingService.class);

        when(embeddingService.generateEmbedding("A"))
                .thenReturn(new float[]{});

        when(embeddingService.generateEmbedding("B"))
                .thenReturn(new float[]{1, 2});

        SimilarityService similarityService =
                new SimilarityService(embeddingService);

        assertThrows(IllegalArgumentException.class, () ->
                similarityService.calculateCosineSimilarity("A", "B"));
    }

}

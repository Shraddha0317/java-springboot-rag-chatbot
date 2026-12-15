
package com.shradha.rag_chatbot.service;

import org.springframework.stereotype.Service;

@Service
public class SimilarityService {

    private final EmbeddingService embeddingService;

    public SimilarityService(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    public double calculateCosineSimilarity(String text1, String text2) {

        float[] vector1 = embeddingService.generateEmbedding(text1);
        float[] vector2 = embeddingService.generateEmbedding(text2);

        // Validate vectors
        if (vector1 == null || vector2 == null) {
            throw new IllegalArgumentException(
                    "Embedding vectors cannot be null");
        }

        if (vector1.length == 0 || vector2.length == 0) {
            throw new IllegalArgumentException(
                    "Embedding vectors cannot be empty");
        }

        if (vector1.length != vector2.length) {
            throw new IllegalArgumentException(
                    "Embedding vectors must have the same dimensions");
        }

        double dotProduct = 0.0;
        double magnitude1 = 0.0;
        double magnitude2 = 0.0;

        for (int i = 0; i < vector1.length; i++) {

            dotProduct += vector1[i] * vector2[i];

            magnitude1 += vector1[i] * vector1[i];

            magnitude2 += vector2[i] * vector2[i];
        }

        if (magnitude1 == 0.0 || magnitude2 == 0.0) {
            throw new IllegalArgumentException(
                    "Cosine similarity cannot be calculated for zero vectors");
        }

        return dotProduct /
                (Math.sqrt(magnitude1) * Math.sqrt(magnitude2));
    }
}

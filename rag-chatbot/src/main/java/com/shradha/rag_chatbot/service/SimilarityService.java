package com.shradha.rag_chatbot.service;


import org.springframework.stereotype.Service;

@Service
public class SimilarityService {
        private final EmbeddingService embeddingService;

    public SimilarityService(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    public  double calculateCosineSimilarity(String text1,String text2){

        float[] vector1= embeddingService.generateEmbedding(text1);
        float[] vector2= embeddingService.generateEmbedding(text2);


        double dotProduct = 0.0;
        double magnitude1 = 0.0;
        double magnitude2 = 0.0;

        for (int i = 0; i < vector1.length; i++){



            dotProduct += vector1[i] * vector2[i];

            magnitude1 += vector1[i] * vector1[i];
            magnitude2 += vector2[i] * vector2[i];
        }
        return dotProduct /
                (Math.sqrt(magnitude1) * Math.sqrt(magnitude2));
    }
}

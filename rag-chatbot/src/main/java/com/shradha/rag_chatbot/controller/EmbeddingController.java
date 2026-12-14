package com.shradha.rag_chatbot.controller;


import com.shradha.rag_chatbot.service.EmbeddingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/embeddings")
public class EmbeddingController {

    private final EmbeddingService embeddingService;


    public EmbeddingController(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }


    @GetMapping
    public Map<String, Object> generateEmbedding(
            @RequestParam String text) {

        float[] vector = embeddingService.generateEmbedding(text);

        return Map.of(
                "text", text,
                "dimensions", vector.length,
                "embedding", vector
        );
    }
}

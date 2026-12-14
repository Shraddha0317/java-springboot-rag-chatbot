package com.shradha.rag_chatbot.controller;


import com.shradha.rag_chatbot.service.SimilarityService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/similarity")
public class SimilarityController {

    private final SimilarityService similarityService;

    public SimilarityController(SimilarityService similarityService) {
        this.similarityService = similarityService;
    }

    @GetMapping
    public Map<String, Object> calculateSimilarity(
            @RequestParam String text1,
            @RequestParam String text2) {

        double score = similarityService
                .calculateCosineSimilarity(text1, text2);

        return Map.of(
                "text1", text1,
                "text2", text2,
                "similarityScore", score
        );
    }
}
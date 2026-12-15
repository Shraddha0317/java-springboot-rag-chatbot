
package com.shradha.rag_chatbot.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class DocumentIngestionService {

    private final PdfExtractionService pdfExtractionService;
    private final TextChunkingService textChunkingService;
    private final EmbeddingService embeddingService;

    public DocumentIngestionService(
            PdfExtractionService pdfExtractionService,
            TextChunkingService textChunkingService,
            EmbeddingService embeddingService) {

        this.pdfExtractionService = pdfExtractionService;
        this.textChunkingService = textChunkingService;
        this.embeddingService = embeddingService;
    }

    public Map<String, Object> ingestDocument(
            MultipartFile file) throws IOException {

        // Step 1: Extract PDF text
        String extractedText =
                pdfExtractionService.extractText(file);

        // Step 2: Split text into chunks
        List<String> chunks =
                textChunkingService.splitIntoChunks(extractedText);

        // Step 3: Generate embedding for each chunk
        List<Integer> embeddingDimensions = new ArrayList<>();

        for (String chunk : chunks) {

            float[] embedding =
                    embeddingService.generateEmbedding(chunk);

            embeddingDimensions.add(embedding.length);
        }

        return Map.of(
                "fileName", file.getOriginalFilename(),
                "totalChunks", chunks.size(),
                "embeddingDimensions", embeddingDimensions
        );
    }
}

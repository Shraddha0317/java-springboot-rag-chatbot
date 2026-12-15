
package com.shradha.rag_chatbot.controller;

import com.shradha.rag_chatbot.service.EmbeddingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class EmbeddingControllerTest {

    private MockMvc mockMvc;
    private EmbeddingService embeddingService;

    @BeforeEach
    void setUp() {

        embeddingService = mock(EmbeddingService.class);

        EmbeddingController controller =
                new EmbeddingController(embeddingService);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();
    }

    @Test
    void shouldGenerateEmbeddingSuccessfully() throws Exception {

        float[] mockVector = {0.12f, 0.34f, 0.56f};

        when(embeddingService.generateEmbedding("Java"))
                .thenReturn(mockVector);

        mockMvc.perform(get("/api/embeddings")
                        .param("text", "Java"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.text").value("Java"))
                .andExpect(jsonPath("$.dimensions").value(3))
                .andExpect(jsonPath("$.embedding[0]").value(0.12))
                .andExpect(jsonPath("$.embedding[1]").value(0.34))
                .andExpect(jsonPath("$.embedding[2]").value(0.56));

        verify(embeddingService, times(1))
                .generateEmbedding("Java");
    }

    @Test
    void shouldReturnBadRequestWhenTextParameterIsMissing()
            throws Exception {

        mockMvc.perform(get("/api/embeddings"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(embeddingService);
    }
}

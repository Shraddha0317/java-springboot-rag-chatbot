
package com.shradha.rag_chatbot.controller;

import com.shradha.rag_chatbot.service.SimilarityService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class SimilarityControllerTest {

    private MockMvc mockMvc;
    private SimilarityService similarityService;

    @BeforeEach
    void setUp() {

        similarityService = mock(SimilarityService.class);

        SimilarityController controller =
                new SimilarityController(similarityService);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();
    }

    @Test
    void shouldCalculateSimilaritySuccessfully() throws Exception {

        when(similarityService.calculateCosineSimilarity(
                "Java", "Java Backend"))
                .thenReturn(0.85);

        mockMvc.perform(get("/api/similarity")
                        .param("text1", "Java")
                        .param("text2", "Java Backend"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.text1").value("Java"))
                .andExpect(jsonPath("$.text2").value("Java Backend"))
                .andExpect(jsonPath("$.similarityScore").value(0.85));

        verify(similarityService, times(1))
                .calculateCosineSimilarity("Java", "Java Backend");
    }

    @Test
    void shouldReturnBadRequestWhenParametersAreMissing()
            throws Exception {

        mockMvc.perform(get("/api/similarity")
                        .param("text1", "Java"))

                .andExpect(status().isBadRequest());

        verifyNoInteractions(similarityService);
    }
}

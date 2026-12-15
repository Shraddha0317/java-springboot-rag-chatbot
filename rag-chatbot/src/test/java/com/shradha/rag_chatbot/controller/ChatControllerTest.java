
package com.shradha.rag_chatbot.controller;

import com.shradha.rag_chatbot.service.OllamaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ChatControllerTest {

    private MockMvc mockMvc;
    private OllamaService ollamaService;

    @BeforeEach
    void setUp() {

        ollamaService = mock(OllamaService.class);

        ChatController controller =
                new ChatController(ollamaService);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();
    }

    @Test
    void shouldGenerateChatResponseSuccessfully() throws Exception {

        when(ollamaService.generateResponse("What is Java?"))
                .thenReturn("Java is a programming language.");

        mockMvc.perform(get("/api/chat")
                        .param("question", "What is Java?"))

                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Java is a programming language."));

        verify(ollamaService, times(1))
                .generateResponse("What is Java?");
    }

    @Test
    void shouldReturnBadRequestWhenQuestionIsMissing()
            throws Exception {

        mockMvc.perform(get("/api/chat"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(ollamaService);
    }
}

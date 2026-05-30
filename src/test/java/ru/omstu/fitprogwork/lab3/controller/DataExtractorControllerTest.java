package ru.omstu.fitprogwork.lab3.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Тест на REST-контроллер DataExtractorController.
 * Эмулирует HTTP-запрос через MockMvc и проверяет JSON-ответ.
 */
@SpringBootTest
@AutoConfigureMockMvc
class DataExtractorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void возвращаетValueПриУспешномЗапросе() throws Exception {
        String body = "{\"type\":\"json\","
                + "\"data\":\"{\\\"name\\\":\\\"Alex\\\"}\","
                + "\"path\":\"/name\"}";

        mockMvc.perform(post("/api/data/extract")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.value").value("Alex"))
                .andExpect(jsonPath("$.error").doesNotExist());
    }

    @Test
    void возвращаетErrorПриНеподдерживаемомТипе() throws Exception {
        String body = "{\"type\":\"csv\","
                + "\"data\":\"x,y\","
                + "\"path\":\"/x\"}";

        mockMvc.perform(post("/api/data/extract")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.error").exists())
                .andExpect(jsonPath("$.value").doesNotExist());
    }
}

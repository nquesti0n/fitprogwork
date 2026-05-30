package ru.omstu.fitprogwork.lab3.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


class JsonExtractorServiceTest {

    private final JsonExtractorService extractor = new JsonExtractorService();

    @Test
    void извлекаетПростоеПоле() throws Exception {
        String data = "{\"name\":\"Alex\"}";
        assertEquals("Alex", extractor.extract(data, "/name"));
    }

    @Test
    void извлекаетВложенноеПоле() throws Exception {
        String data = "{\"user\":{\"name\":\"Alex\"}}";
        assertEquals("Alex", extractor.extract(data, "/user/name"));
    }

    @Test
    void извлекаетЭлементМассива() throws Exception {
        String data = "{\"skills\":[\"Java\",\"SQL\",\"Git\"]}";
        assertEquals("SQL", extractor.extract(data, "/skills/1"));
    }

    @Test
    void бросаетОшибкуПриНенайденномПути() {
        String data = "{\"name\":\"Alex\"}";
        assertThrows(Exception.class, () -> extractor.extract(data, "/missing"));
    }
}

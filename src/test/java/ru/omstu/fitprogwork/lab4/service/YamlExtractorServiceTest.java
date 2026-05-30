package ru.omstu.fitprogwork.lab4.service;

import org.junit.jupiter.api.Test;
import ru.omstu.fitprogwork.lab3.service.YamlExtractorService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit-тесты на YamlExtractorService (без Spring-контекста).
 * Проверяют сам алгоритм парсинга YAML.
 */
class YamlExtractorServiceTest {

    private final YamlExtractorService extractor = new YamlExtractorService();

    @Test
    void извлекаетПростоеПоле() throws Exception {
        String data = "name: Alex";
        assertEquals("Alex", extractor.extract(data, "/name"));
    }

    @Test
    void извлекаетВложенноеПоле() throws Exception {
        String data = "user:\n  name: Alex";
        assertEquals("Alex", extractor.extract(data, "/user/name"));
    }

    @Test
    void извлекаетЭлементМассива() throws Exception {
        String data = "skills:\n  - Java\n  - SQL\n  - Git";
        assertEquals("SQL", extractor.extract(data, "/skills/1"));
    }

    @Test
    void бросаетОшибкуПриНенайденномПути() {
        String data = "name: Alex";
        assertThrows(Exception.class, () -> extractor.extract(data, "/missing"));
    }
}

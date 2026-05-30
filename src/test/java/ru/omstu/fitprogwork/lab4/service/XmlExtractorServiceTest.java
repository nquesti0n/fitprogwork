package ru.omstu.fitprogwork.lab4.service;

import org.junit.jupiter.api.Test;
import ru.omstu.fitprogwork.lab3.service.XmlExtractorService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit-тесты на XmlExtractorService (без Spring-контекста).
 * Проверяют сам алгоритм парсинга XML.
 */
class XmlExtractorServiceTest {

    private final XmlExtractorService extractor = new XmlExtractorService();

    @Test
    void извлекаетПростоеПоле() throws Exception {
        String data = "<root><name>Alex</name></root>";
        assertEquals("Alex", extractor.extract(data, "/name"));
    }

    @Test
    void извлекаетВложенноеПоле() throws Exception {
        String data = "<root><user><name>Alex</name></user></root>";
        assertEquals("Alex", extractor.extract(data, "/user/name"));
    }

    @Test
    void бросаетОшибкуПриНенайденномПути() {
        String data = "<root><name>Alex</name></root>";
        assertThrows(Exception.class, () -> extractor.extract(data, "/missing"));
    }
}

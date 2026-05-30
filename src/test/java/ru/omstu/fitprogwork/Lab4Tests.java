package ru.omstu.fitprogwork;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.omstu.fitprogwork.lab3.dto.ExtractRequest;
import ru.omstu.fitprogwork.lab3.service.CacheService;
import ru.omstu.fitprogwork.lab3.service.DataProcessingService;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class Lab4Tests {

    @Autowired
    private DataProcessingService processingService;

    @Autowired
    private CacheService cacheService;

    @BeforeEach
    void очиститьКэшПередКаждымТестом() {
        cacheService.clear();
    }

    @Test
    void testJsonExtraction() throws Exception {
        ExtractRequest request = new ExtractRequest();
        request.setType("json");
        request.setData("{\"name\": \"Alex\"}");
        request.setPath("/name");

        String result = processingService.process(request);
        assertEquals("Alex", result);
    }

    @Test
    void testXmlExtraction() throws Exception {
        ExtractRequest request = new ExtractRequest();
        request.setType("xml");
        request.setData("<root><name>Alex</name></root>");
        request.setPath("/name");

        String result = processingService.process(request);
        assertEquals("Alex", result);
    }

    @Test
    void testYamlExtraction() throws Exception {
        ExtractRequest request = new ExtractRequest();
        request.setType("yaml");
        request.setData("name: Alex");
        request.setPath("/name");

        String result = processingService.process(request);
        assertEquals("Alex", result);
    }

    @Test
    void testCacheWorks() throws Exception {
        ExtractRequest req1 = new ExtractRequest();
        req1.setType("json");
        req1.setData("{\"city\": \"Omsk\"}");
        req1.setPath("/city");

        ExtractRequest req2 = new ExtractRequest();
        req2.setType("json");
        req2.setData("{\"name\": \"Alex\"}");
        req2.setPath("/name");

        System.out.println("Кэш до запросов:           " + cacheService.getCacheAsString());

        processingService.process(req1);
        System.out.println("Кэш после первого запроса: " + cacheService.getCacheAsString());

        processingService.process(req2);
        System.out.println("Кэш после второго запроса: " + cacheService.getCacheAsString());

        assertEquals(2, cacheService.size());
    }
}

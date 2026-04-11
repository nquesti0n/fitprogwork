package ru.omstu.fitprogwork;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.omstu.fitprogwork.lab3.dto.ExtractRequest;
import ru.omstu.fitprogwork.lab3.service.DataProcessingService;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class Lab4Tests {

    @Autowired
    private DataProcessingService processingService;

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
    void testCacheWorks() throws Exception {
        ExtractRequest request = new ExtractRequest();
        request.setType("json");
        request.setData("{\"city\": \"Omsk\"}");
        request.setPath("/city");

        // Первый вызов (посчитает и закеширует)
        long start1 = System.currentTimeMillis();
        processingService.process(request);
        long end1 = System.currentTimeMillis();
        long time1 = end1 - start1;
        System.out.println("Первый запрос занял: " + time1 + " мс");

        // Второй вызов (должен быть мгновенным из кеша)
        long start2 = System.currentTimeMillis();
        String result = processingService.process(request);
        long end2 = System.currentTimeMillis();
        long time2 = end2 - start2;
        System.out.println("Второй запрос (из кеша) занял: " + time2 + " мс");

        assertEquals("Omsk", result);
    }
}

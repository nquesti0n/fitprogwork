package ru.omstu.fitprogwork.lab3.controller;

import ru.omstu.fitprogwork.lab3.dto.ExtractRequest;
import ru.omstu.fitprogwork.lab3.dto.ExtractResponse;
import ru.omstu.fitprogwork.lab3.service.DataProcessingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/data") // Базовый путь для всего контроллера
public class DataExtractorController {

    private final DataProcessingService processingService;


    public DataExtractorController(DataProcessingService processingService) {
        this.processingService = processingService;
    }


    @PostMapping("/extract")
    public ExtractResponse extractData(@RequestBody ExtractRequest request) {
        try {
            // Пытаемся обработать данные
            String result = processingService.process(request);
            return new ExtractResponse(result, null); // Возвращаем value
        } catch (Exception e) {
            // Если ошибка 
            return new ExtractResponse(null, e.getMessage()); // Возвращаем error
        }
    }
}

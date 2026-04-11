package ru.omstu.fitprogwork.lab3.service;

import ru.omstu.fitprogwork.lab3.dto.ExtractRequest;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Map;

@Service
public class DataProcessingService {
    private final Map<String, DataExtractorService> extractors;
    private final CacheService cacheService; // Добавляем кеш

    @Autowired
    public DataProcessingService(Map<String, DataExtractorService> extractors, CacheService cacheService) {
        this.extractors = extractors;
        this.cacheService = cacheService;
    }

    public String process(ExtractRequest request) throws Exception {
        // 1. Проверяем в кеше
        String cachedValue = cacheService.get(request);
        if (cachedValue != null) return cachedValue;

        // 2. Если в кеше нет — считаем
        DataExtractorService extractor = extractors.get(request.getType().toLowerCase());
        if (extractor == null) throw new Exception("Неподдерживаемый тип");
        
        String result = extractor.extract(request.getData(), request.getPath());

        // 3. Сохраняем в кеш на будущее
        cacheService.put(request, result);
        
        return result;
    }
}

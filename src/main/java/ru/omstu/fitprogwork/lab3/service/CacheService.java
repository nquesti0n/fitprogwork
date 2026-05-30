package ru.omstu.fitprogwork.lab3.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.omstu.fitprogwork.lab3.dto.ExtractRequest;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CacheService {
    private static final Logger logger = LoggerFactory.getLogger(CacheService.class);
    private final Map<ExtractRequest, String> cache = new ConcurrentHashMap<>();

    public String get(ExtractRequest request) {
        String value = cache.get(request);
        if (value != null) {
            logger.info("Данные взяты из кеша для пути: {}", request.getPath());
        }
        return value;
    }

    public void put(ExtractRequest request, String value) {
        logger.info("Результаты сохранены в кеш для пути: {}", request.getPath());
        cache.put(request, value);
    }

    public int size() {
        return cache.size();
    }

    public void clear() {
        cache.clear();
    }

    public Map<ExtractRequest, String> getCache() {
        return cache;
    }
}

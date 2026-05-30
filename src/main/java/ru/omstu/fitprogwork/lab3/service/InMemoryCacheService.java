package ru.omstu.fitprogwork.lab3.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.omstu.fitprogwork.lab3.dto.ExtractRequest;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Реализация кэша в памяти (Map) — наследие ЛР4.
 *
 * В ЛР5 остаётся как альтернативная реализация интерфейса CacheService.
 * Основной по умолчанию сделан DbCacheService (помечен @Primary).
 */
@Service("inMemoryCacheService")
public class InMemoryCacheService implements CacheService {

    private static final Logger logger = LoggerFactory.getLogger(InMemoryCacheService.class);
    private final Map<ExtractRequest, String> cache = new ConcurrentHashMap<>();

    @Override
    public String get(ExtractRequest request) {
        String value = cache.get(request);
        if (value != null) {
            logger.info("[Map] Данные взяты из кеша для пути: {}", request.getPath());
        }
        return value;
    }

    @Override
    public void put(ExtractRequest request, String value) {
        logger.info("[Map] Результаты сохранены в кеш для пути: {}", request.getPath());
        cache.put(request, value);
    }

    @Override
    public int size() {
        return cache.size();
    }

    @Override
    public void clear() {
        cache.clear();
    }

    @Override
    public String getCacheAsString() {
        return cache.toString();
    }
}

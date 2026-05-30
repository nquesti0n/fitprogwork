package ru.omstu.fitprogwork.lab3.service;

import ru.omstu.fitprogwork.lab3.dto.ExtractRequest;

/**
 * Интерфейс сервиса кэширования (ЛР5).
 *
 * Две реализации:
 *  - InMemoryCacheService — хранение в Map (как было в ЛР4).
 *  - DbCacheService       — хранение в HSQLDB через JPA (ЛР5).
 */
public interface CacheService {

    /** Получить значение из кэша. null — если не найдено. */
    String get(ExtractRequest request);

    /** Сохранить значение в кэш. */
    void put(ExtractRequest request, String value);

    /** Текущее количество записей в кэше. */
    int size();

    /** Очистить кэш полностью. */
    void clear();

    /** Удобочитаемое представление содержимого кэша — для отладки/тестов. */
    String getCacheAsString();
}

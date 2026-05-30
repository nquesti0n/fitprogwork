package ru.omstu.fitprogwork.db;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.omstu.fitprogwork.lab3.dto.ExtractRequest;
import ru.omstu.fitprogwork.lab3.service.CacheService;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.HexFormat;
import java.util.Optional;

/**
 * Реализация кэша в БД через JPA (ЛР5).
 *
 * Помечен @Primary — именно эту реализацию Spring инжектит в DataProcessingService по умолчанию.
 * Ключом записи в таблице служит SHA-256-хэш от (type + data + path) — компактный и уникальный.
 */
@Service("dbCacheService")
@Primary
public class DbCacheService implements CacheService {

    private static final Logger logger = LoggerFactory.getLogger(DbCacheService.class);

    private final CacheEntryRepository repository;

    @Autowired
    public DbCacheService(CacheEntryRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public String get(ExtractRequest request) {
        String key = computeKey(request);
        Optional<CacheEntry> entry = repository.findByRequestKey(key);
        if (entry.isPresent()) {
            logger.info("[DB] Данные взяты из кеша для пути: {}", request.getPath());
            return entry.get().getValue();
        }
        return null;
    }

    @Override
    @Transactional
    public void put(ExtractRequest request, String value) {
        String key = computeKey(request);
        logger.info("[DB] Результаты сохранены в кеш для пути: {}", request.getPath());
        repository.save(new CacheEntry(key, value, Instant.now()));
    }

    @Override
    @Transactional(readOnly = true)
    public int size() {
        return (int) repository.count();
    }

    @Override
    @Transactional
    public void clear() {
        repository.deleteAll();
    }

    @Override
    @Transactional(readOnly = true)
    public String getCacheAsString() {
        return repository.findAll().toString();
    }

    /** Считает SHA-256 от (type|data|path) — это и есть ключ записи в БД. */
    private String computeKey(ExtractRequest request) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            String input = request.getType() + "|" + request.getData() + "|" + request.getPath();
            byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            // На крайний случай — комбинированный fallback
            return request.getType() + "|" + request.getData().hashCode() + "|" + request.getPath();
        }
    }
}

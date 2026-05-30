package ru.omstu.fitprogwork.db;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

/**
 * Планировщики очистки кэша (ЛР5, задание 2).
 *
 * 1) Каждые 30 секунд удаляем записи старше 60 секунд.
 * 2) Каждое воскресенье в 00:00 — полная очистка таблицы кэша.
 *
 * Оба метода обёрнуты в try/catch — если случится ошибка БД,
 * она логируется, а транзакция откатывается (коннект возвращается в пул).
 */
@Component
public class CacheCleanupScheduler {

    private static final Logger logger = LoggerFactory.getLogger(CacheCleanupScheduler.class);

    @Autowired
    private CacheEntryRepository repository;

    /**
     * Запускается каждые 30 секунд (30 000 мс).
     * Удаляет все записи, созданные более 60 секунд назад.
     */
    @Scheduled(fixedRate = 30_000)
    @Transactional
    public void removeOldEntries() {
        try {
            Instant threshold = Instant.now().minus(60, ChronoUnit.SECONDS);
            int deleted = repository.deleteOlderThan(threshold);
            logger.info("[Scheduler] Удалено старых записей кэша (старше 60 сек): {}", deleted);
        } catch (Exception e) {
            logger.error("[Scheduler] Ошибка при удалении старых записей: {}", e.getMessage(), e);
            // Транзакция откатится автоматически, коннект вернётся в пул
        }
    }

    /**
     * Запускается каждое воскресенье в 00:00:00.
     * Полностью очищает таблицу кэша.
     *
     * Формат cron: "сек мин час день месяц день_недели"
     */
    @Scheduled(cron = "0 0 0 * * SUN")
    @Transactional
    public void clearAllOnSunday() {
        try {
            long count = repository.count();
            repository.deleteAll();
            logger.info("[Scheduler] Воскресная очистка кэша. Удалено записей: {}", count);
        } catch (Exception e) {
            logger.error("[Scheduler] Ошибка при очистке таблицы: {}", e.getMessage(), e);
        }
    }
}

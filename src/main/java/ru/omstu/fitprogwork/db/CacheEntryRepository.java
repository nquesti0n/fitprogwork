package ru.omstu.fitprogwork.db;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Optional;

/**
 * Spring Data JPA-репозиторий для CacheEntry (ЛР5).
 * Получает базовые CRUD-методы автоматически (save, findById, findAll, deleteAll, count, ...).
 */
public interface CacheEntryRepository extends JpaRepository<CacheEntry, Long> {

    /** Найти запись кэша по уникальному ключу запроса. */
    Optional<CacheEntry> findByRequestKey(String requestKey);

    /** Удалить все записи, созданные раньше указанного момента. Возвращает количество удалённых. */
    @Modifying
    @Query("DELETE FROM CacheEntry c WHERE c.createdAt < :threshold")
    int deleteOlderThan(@Param("threshold") Instant threshold);
}

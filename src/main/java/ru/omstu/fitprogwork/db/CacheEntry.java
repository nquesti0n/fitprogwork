package ru.omstu.fitprogwork.db;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

import java.time.Instant;

/**
 * JPA-сущность = таблица кэша в БД (ЛР5).
 *
 * Поля:
 *  - id          — суррогатный первичный ключ, автоинкремент
 *  - requestKey  — SHA-256-хэш от (type + data + path), уникален, по нему ищем
 *  - value       — результат извлечения (хранится как CLOB на случай длинных значений)
 *  - createdAt   — время создания записи (нужно планировщику для удаления старых)
 */
@Entity
@Table(name = "cache_entries")
public class CacheEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "request_key", nullable = false, unique = true, length = 128)
    private String requestKey;

    @Lob
    @Column(name = "value", nullable = false)
    private String value;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    public CacheEntry() {
    }

    public CacheEntry(String requestKey, String value, Instant createdAt) {
        this.requestKey = requestKey;
        this.value = value;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRequestKey() { return requestKey; }
    public void setRequestKey(String requestKey) { this.requestKey = requestKey; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "CacheEntry{id=" + id
                + ", value=" + value
                + ", createdAt=" + createdAt + "}";
    }
}

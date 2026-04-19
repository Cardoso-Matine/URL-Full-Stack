package com.urlshortener.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "url_mappings")
public class UrlMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 10)
    private String shortCode;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String originalUrl;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "access_count", nullable = false)
    private Long accessCount = 0L;

    public UrlMapping() {}

    public UrlMapping(Long id, String shortCode, String originalUrl, LocalDateTime createdAt, Long accessCount) {
        this.id = id;
        this.shortCode = shortCode;
        this.originalUrl = originalUrl;
        this.createdAt = createdAt;
        this.accessCount = accessCount;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (accessCount == null) accessCount = 0L;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getShortCode() { return shortCode; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }

    public String getOriginalUrl() { return originalUrl; }
    public void setOriginalUrl(String originalUrl) { this.originalUrl = originalUrl; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public Long getAccessCount() { return accessCount; }
    public void setAccessCount(Long accessCount) { this.accessCount = accessCount; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String shortCode;
        private String originalUrl;
        private LocalDateTime createdAt;
        private Long accessCount = 0L;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder shortCode(String shortCode) { this.shortCode = shortCode; return this; }
        public Builder originalUrl(String originalUrl) { this.originalUrl = originalUrl; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder accessCount(Long accessCount) { this.accessCount = accessCount; return this; }

        public UrlMapping build() {
            return new UrlMapping(id, shortCode, originalUrl, createdAt, accessCount);
        }
    }
}
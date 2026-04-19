package com.urlshortener.dto;

public class UrlResponse {

    private String shortCode;
    private String shortUrl;
    private String originalUrl;
    private Long accessCount;

    public UrlResponse() {}

    public UrlResponse(String shortCode, String shortUrl, String originalUrl, Long accessCount) {
        this.shortCode = shortCode;
        this.shortUrl = shortUrl;
        this.originalUrl = originalUrl;
        this.accessCount = accessCount;
    }

    public String getShortCode() { return shortCode; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }

    public String getShortUrl() { return shortUrl; }
    public void setShortUrl(String shortUrl) { this.shortUrl = shortUrl; }

    public String getOriginalUrl() { return originalUrl; }
    public void setOriginalUrl(String originalUrl) { this.originalUrl = originalUrl; }

    public Long getAccessCount() { return accessCount; }
    public void setAccessCount(Long accessCount) { this.accessCount = accessCount; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String shortCode;
        private String shortUrl;
        private String originalUrl;
        private Long accessCount;

        public Builder shortCode(String shortCode) { this.shortCode = shortCode; return this; }
        public Builder shortUrl(String shortUrl) { this.shortUrl = shortUrl; return this; }
        public Builder originalUrl(String originalUrl) { this.originalUrl = originalUrl; return this; }
        public Builder accessCount(Long accessCount) { this.accessCount = accessCount; return this; }

        public UrlResponse build() {
            return new UrlResponse(shortCode, shortUrl, originalUrl, accessCount);
        }
    }
}
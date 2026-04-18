package com.urlshortener.service;

import com.urlshortener.dto.UrlRequest;
import com.urlshortener.dto.UrlResponse;
import com.urlshortener.model.UrlMapping;
import com.urlshortener.repository.UrlMappingRepository;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UrlShorteningService {

    private final UrlMappingRepository urlMappingRepository;

    @Value("${server.servlet.context-path:}")
    private String contextPath;

    private static final int SHORT_CODE_LENGTH = 6;

    /**
     * Shortens a long URL and stores it in the database
     */
    public UrlResponse shortenUrl(UrlRequest request) {
        // Check if URL already exists
        Optional<UrlMapping> existingUrl = urlMappingRepository.findByOriginalUrl(request.getOriginalUrl());
        
        if (existingUrl.isPresent()) {
            return mapToResponse(existingUrl.get());
        }

        // Generate unique short code
        String shortCode = generateUniqueShortCode();

        // Save URL mapping
        UrlMapping urlMapping = UrlMapping.builder()
                .shortCode(shortCode)
                .originalUrl(request.getOriginalUrl())
                .accessCount(0L)
                .build();

        UrlMapping saved = urlMappingRepository.save(urlMapping);
        return mapToResponse(saved);
    }

    /**
     * Retrieves the original URL by short code
     */
    public Optional<UrlMapping> getOriginalUrl(String shortCode) {
        Optional<UrlMapping> urlMapping = urlMappingRepository.findByShortCode(shortCode);
        
        // Increment access count if found
        if (urlMapping.isPresent()) {
            UrlMapping mapping = urlMapping.get();
            mapping.setAccessCount(mapping.getAccessCount() + 1);
            urlMappingRepository.save(mapping);
        }

        return urlMapping;
    }

    /**
     * Generates a unique short code
     */
    private String generateUniqueShortCode() {
        String shortCode;
        boolean isUnique = false;

        do {
            shortCode = RandomStringUtils.randomAlphanumeric(SHORT_CODE_LENGTH);
            isUnique = urlMappingRepository.findByShortCode(shortCode).isEmpty();
        } while (!isUnique);

        return shortCode;
    }

    /**
     * Maps UrlMapping entity to UrlResponse DTO
     */
    private UrlResponse mapToResponse(UrlMapping urlMapping) {
        return UrlResponse.builder()
                .shortCode(urlMapping.getShortCode())
                .shortUrl(String.format("http://localhost:8080%s/shorten/%s", contextPath, urlMapping.getShortCode()))
                .originalUrl(urlMapping.getOriginalUrl())
                .accessCount(urlMapping.getAccessCount())
                .build();
    }
}

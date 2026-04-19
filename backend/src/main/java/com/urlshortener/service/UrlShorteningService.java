package com.urlshortener.service;

import com.urlshortener.dto.UrlRequest;
import com.urlshortener.dto.UrlResponse;
import com.urlshortener.model.UrlMapping;
import com.urlshortener.repository.UrlMappingRepository;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UrlShorteningService {

    private final UrlMappingRepository urlMappingRepository;

    @Value("${server.servlet.context-path:}")
    private String contextPath;

    private static final int SHORT_CODE_LENGTH = 6;

    public UrlShorteningService(UrlMappingRepository urlMappingRepository) {
        this.urlMappingRepository = urlMappingRepository;
    }

    public UrlResponse shortenUrl(UrlRequest request) {
        Optional<UrlMapping> existing = urlMappingRepository.findByOriginalUrl(request.getOriginalUrl());
        if (existing.isPresent()) {
            return mapToResponse(existing.get());
        }

        String shortCode = generateUniqueShortCode();

        UrlMapping urlMapping = UrlMapping.builder()
                .shortCode(shortCode)
                .originalUrl(request.getOriginalUrl())
                .accessCount(0L)
                .build();

        return mapToResponse(urlMappingRepository.save(urlMapping));
    }

    public Optional<UrlMapping> getOriginalUrl(String shortCode) {
        Optional<UrlMapping> urlMapping = urlMappingRepository.findByShortCode(shortCode);
        if (urlMapping.isPresent()) {
            UrlMapping mapping = urlMapping.get();
            mapping.setAccessCount(mapping.getAccessCount() + 1);
            urlMappingRepository.save(mapping);
        }
        return urlMapping;
    }

    private String generateUniqueShortCode() {
        String shortCode;
        do {
            shortCode = RandomStringUtils.randomAlphanumeric(SHORT_CODE_LENGTH);
        } while (!urlMappingRepository.findByShortCode(shortCode).isEmpty());
        return shortCode;
    }

    private UrlResponse mapToResponse(UrlMapping urlMapping) {
        return UrlResponse.builder()
                .shortCode(urlMapping.getShortCode())
                .shortUrl(String.format("http://localhost:8080%s/v1/shorten/%s",
                        contextPath, urlMapping.getShortCode()))
                .originalUrl(urlMapping.getOriginalUrl())
                .accessCount(urlMapping.getAccessCount())
                .build();
    }
}
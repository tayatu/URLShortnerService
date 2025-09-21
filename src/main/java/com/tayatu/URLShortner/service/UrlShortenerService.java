package com.tayatu.URLShortner.service;

import com.tayatu.URLShortner.model.UrlMapping;
import com.tayatu.URLShortner.repository.UrlMappingRepository;
import com.tayatu.URLShortner.util.Base62Converter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;


@Service
public class UrlShortenerService {

    @Autowired
    private UrlMappingRepository urlMappingRepository;

    @Autowired
    private Base62Converter base62Converter;

    public ResponseEntity<Map<String, String>> shortenUrl(String originalUrl) {

        Optional<UrlMapping> existing = urlMappingRepository.findByOriginalUrl(originalUrl);
        if (existing.isPresent()) {
            return ResponseEntity.ok(Map.of("shortUrl", existing.get().getShortCode()));
        }

        UrlMapping newMapping = new UrlMapping();
        newMapping.setOriginalUrl(originalUrl);
        UrlMapping savedMapping = urlMappingRepository.save(newMapping);

        String shortCode = base62Converter.encode(savedMapping.getId());

        savedMapping.setShortCode(shortCode);
        urlMappingRepository.save(savedMapping);

        return ResponseEntity.ok(Map.of("shortUrl", shortCode));
    }


    public ResponseEntity<Map<String, String>> getOriginalUrl(String shortCode) {
        System.out.println(urlMappingRepository.findById(shortCode));
        return urlMappingRepository.findById(shortCode)
                .map(mapping -> ResponseEntity.ok(Map.of("originalUrl", mapping.getOriginalUrl())))
                .orElse(ResponseEntity.notFound().build());
    }
}
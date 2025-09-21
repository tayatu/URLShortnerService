package com.tayatu.URLShortner.repository;

import com.tayatu.URLShortner.model.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlMappingRepository extends JpaRepository<UrlMapping, String> {
    UrlMapping findByShortCode(String shortCode);


    Optional<UrlMapping> findByOriginalUrl(String originalUrl);
}

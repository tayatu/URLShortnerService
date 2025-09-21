package com.tayatu.URLShortner.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@Entity
@Table(name = "url_mapping", indexes = {
        @Index(name = "idx_short_code", columnList = "shortCode", unique = true) // Crucial for fast lookup
})
public class UrlMapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Auto-generated ID used for Base62 conversion

    @Column(nullable = false, length = 2048)
    private String originalUrl;

    // This will be null initially and populated after the ID is generated
    @Column(unique = true, length = 10)
    private String shortCode;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    public UrlMapping(String originalUrl) {
        this.originalUrl = originalUrl;
    }
}
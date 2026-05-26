package com.olivertech.urlshortener.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;


@Document(collection = "urls")
public class UrlEntity {

    @Id
    private String id;

    private final String fullUrl;

    @Indexed(expireAfter = "0s")
    private Instant expiresAt;

    public UrlEntity(String id, String fullUrl, Instant expiresAt){
        this.id = id;
        this.fullUrl = fullUrl;
        this.expiresAt = expiresAt;
    }

    public static UrlEntity create(String id, String fullUrl, long ttlSeconds){
        return new UrlEntity(id, fullUrl, Instant.now().plusSeconds(ttlSeconds));
    }

    public String getId() {
        return id;
    }

    public String getFullUrl() {
        return fullUrl;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

}

package com.olivertech.urlshortener.service;

import com.olivertech.urlshortener.dto.ShortenUrlRequest;
import com.olivertech.urlshortener.dto.ShortenUrlResponse;
import com.olivertech.urlshortener.entities.UrlEntity;
import com.olivertech.urlshortener.exception.UrlNotFoundException;
import com.olivertech.urlshortener.repository.UrlRepository;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class Shortener implements UrlShortenerService{

    private final UrlRepository urlRepository;

    @Value("${url.ttl-seconds:60}")
    private long ttlSeconds;

    public Shortener(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    @Override
    public ShortenUrlResponse shortenUrl(ShortenUrlRequest request, String baseUrl) {
        String id = generateUniqueId();
        UrlEntity entity = UrlEntity.create(id, request.url(), ttlSeconds);
        urlRepository.save(entity);
        String shortUrl = baseUrl.replace("shorten-url", id);
        return new ShortenUrlResponse(shortUrl);
    }

    @Override
    public String redirectUrl(String id){
        return urlRepository.findById(id)
                .map(UrlEntity::getFullUrl)
                .orElseThrow(UrlNotFoundException::new);
    }

    private String generateUniqueId() {
        String id;
        do {
            id = RandomStringUtils.secure().nextAlphanumeric(5, 10);
        } while (urlRepository.existsById(id));
        return id;
    }
}


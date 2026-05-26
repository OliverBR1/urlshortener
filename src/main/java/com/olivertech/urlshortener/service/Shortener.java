package com.olivertech.urlshortener.service;

import com.olivertech.urlshortener.dto.ShortenUrlRequest;
import com.olivertech.urlshortener.dto.ShortenUrlResponse;
import com.olivertech.urlshortener.entities.UrlEntity;
import com.olivertech.urlshortener.repository.UrlRepository;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class Shortener {

    private final UrlRepository urlRepository;

    public Shortener(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    public ShortenUrlResponse shortenUrl(ShortenUrlRequest request, String baseUrl) {
        String id = generateUniqueId();

        urlRepository.save(new UrlEntity(id, request.url(), new Date(System.currentTimeMillis() + 60_000)));

        String redirectUrl = baseUrl.replace("shorten-url", id);

        return new ShortenUrlResponse(redirectUrl);
    }

    private String generateUniqueId() {
        String id;
        do {
            id = RandomStringUtils.secure().nextAlphanumeric(5, 10);
        } while (urlRepository.existsById(id));
        return id;
    }
}


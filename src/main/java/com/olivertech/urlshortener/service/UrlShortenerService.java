package com.olivertech.urlshortener.service;

import com.olivertech.urlshortener.dto.ShortenUrlRequest;
import com.olivertech.urlshortener.dto.ShortenUrlResponse;

public interface UrlShortenerService {
    ShortenUrlResponse shortenUrl(ShortenUrlRequest request, String baseUrl);
    String redirectUrl(String id);
}

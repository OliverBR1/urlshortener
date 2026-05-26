package com.olivertech.urlshortener.controller;

import com.olivertech.urlshortener.dto.ShortenUrlRequest;
import com.olivertech.urlshortener.dto.ShortenUrlResponse;
import com.olivertech.urlshortener.service.Shortener;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class UrlController {

    private final Shortener shortenerService;

    public UrlController(Shortener shortenerService) {
        this.shortenerService = shortenerService;
    }

    @PostMapping(value = "/shorten-url")
    public ResponseEntity<ShortenUrlResponse> shortenUrl(@RequestBody ShortenUrlRequest request,
                                                         HttpServletRequest servletRequest) {
        String baseUrl = servletRequest.getRequestURL().toString();
        ShortenUrlResponse response = shortenerService.shortenUrl(request, baseUrl);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Void> redirect(@PathVariable("id") String id) {
        String fullUrl = shortenerService.redirectUrl(id);
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(fullUrl));
        return ResponseEntity.status(HttpStatus.FOUND).headers(headers).build();
    }
}

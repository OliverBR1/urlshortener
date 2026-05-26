package com.olivertech.urlshortener.controller;

import com.olivertech.urlshortener.dto.ShortenUrlRequest;
import com.olivertech.urlshortener.dto.ShortenUrlResponse;
import com.olivertech.urlshortener.repository.UrlRepository;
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
    private final UrlRepository urlRepository;

    public UrlController(Shortener shortenerService, UrlRepository urlRepository) {
        this.shortenerService = shortenerService;
        this.urlRepository = urlRepository;
    }

    @PostMapping(value = "/shorten-url")
    public ResponseEntity<ShortenUrlResponse> shortenUrl(@RequestBody ShortenUrlRequest request,
                                                         HttpServletRequest servletRequest) {
        String baseUrl = servletRequest.getRequestURL().toString();
        ShortenUrlResponse response = shortenerService.shortenUrl(request, baseUrl);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Void> redirect(@PathVariable("id") String id){
        var url = urlRepository.findById(id);

        if(url.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(url.get().getFullUrl()));

        return ResponseEntity.status(HttpStatus.FOUND).headers(headers).build();
    }
}

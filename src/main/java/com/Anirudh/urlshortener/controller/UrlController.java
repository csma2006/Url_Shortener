package com.Anirudh.urlshortener.controller;
import com.Anirudh.urlshortener.service.UrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/urls")


public class UrlController {
    private final UrlService urlService;
    private UrlController(UrlService urlservice){
        this.urlService = urlservice;
    }
    @PostMapping
    public String createShortUrl(@RequestBody String longURL){
        String shortul = urlService.generateShortCode(longURL);
        return shortul;
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode, @RequestHeader(value ="User-Agent",required = false) String UserAgent) {
        String longUrl = urlService.getLongUrl(shortCode);
        urlService.recordclick(shortCode, UserAgent);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(URI.create(longUrl))
                .build();
    }

}

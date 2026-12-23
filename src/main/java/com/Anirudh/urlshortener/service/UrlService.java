package com.Anirudh.urlshortener.service;

import com.Anirudh.urlshortener.exception.UrlNotFoundException;
import com.Anirudh.urlshortener.model.ClickEvent;
import com.Anirudh.urlshortener.model.UrlMapping;
import com.Anirudh.urlshortener.repository.ClickEventRepository;
import com.Anirudh.urlshortener.repository.UrlMappingRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.Year;
import java.util.*;
import java.lang.String;

@Service
public class UrlService {
    private final UrlMappingRepository repository;
    private final ClickEventRepository clickEventRepository;

    public UrlService(UrlMappingRepository repository, ClickEventRepository clickEventRepository) {
        this.repository = repository;
        this.clickEventRepository = clickEventRepository;
    } //constructor

    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890abcdefghijklmnopqrstuvwxyz";

    public String generateShortCode(String longUrl) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            int index = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(index));
        }
        String shortcode = sb.toString();
        UrlMapping mapping = new UrlMapping();
        mapping.setShortCode(shortcode);
        mapping.setLongUrl(longUrl);
        repository.save(mapping);
        return shortcode;
    }

    public void recordclick(String shortCode, String UserAgent) {
        ClickEvent Clk = new ClickEvent();
        Clk.setShortCode(shortCode);
        Clk.setClickedAt(Instant.now());
        Clk.setUserAgent(UserAgent);
        clickEventRepository.save(Clk);

    }
    public long CountClick(String shortCode){
        UrlMapping mapping = repository.findByShortCode(shortCode);
        if(mapping == null){
            return 0;
        }
        long Count = clickEventRepository.countByShortCode(shortCode);
        return Count;
    }
    public String getLongUrl(String shortCode) {
        UrlMapping mapping = repository.findByShortCode(shortCode);

        if (mapping == null) {
            UrlNotFoundException ex = new UrlNotFoundException("Short URL not found: " + shortCode);
            throw ex;
        }
        return mapping.getLongUrl();
    }

}



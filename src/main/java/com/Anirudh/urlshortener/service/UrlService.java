package com.Anirudh.urlshortener.service;

import com.Anirudh.urlshortener.exception.UrlNotFoundException;
import com.Anirudh.urlshortener.model.ClickEvent;
import com.Anirudh.urlshortener.model.UrlMapping;
import com.Anirudh.urlshortener.repository.ClickEventRepository;
import com.Anirudh.urlshortener.repository.UrlMappingRepository;
import com.Anirudh.urlshortener.utility.Base62;
import jakarta.transaction.Transactional;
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
    @Transactional
    public String generateShortCode(String longUrl) {
        UrlMapping mapping = new UrlMapping();
        mapping.setLongUrl(longUrl);
        mapping = repository.save(mapping);
        String shortcode = Base62.encode(mapping.getId());
        mapping.setShortCode(shortcode);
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
package com.Anirudh.urlshortener.service;
import com.Anirudh.urlshortener.exception.UrlNotFoundException;
import com.Anirudh.urlshortener.model.ClickEvent;
import com.Anirudh.urlshortener.repository.UrlMappingRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.lang.String;

@Service
public class UrlService {
      private final UrlMappingRepository repository;
      public UrlService(UrlMappingRepository repository){
          this.repository = repository;
      }
      private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890abcdefghijklmnopqrstuvwxyz";
      public String generateShortCode(String longUrl){
          Random random = new Random();
          StringBuilder sb = new StringBuilder();
          for(int i=0;i<5;i++){
              int index = random.nextInt(CHARACTERS.length());
              sb.append(CHARACTERS.charAt(index));
          }
          String shortcode = sb.toString();
          ClickEvent mapping = new ClickEvent();
          mapping.setShortCode(shortcode);
          mapping.setLongUrl(longUrl);
          repository.save(mapping);
          return shortcode;
      }
      public String getLongUrl(String shortCode) {
        ClickEvent mapping = repository.findByShortCode(shortCode);
        if(mapping == null){
            UrlNotFoundException ex = new UrlNotFoundException(shortCode);
            throw ex;
        }
        return mapping.getLongUrl();
        }

}



package com.Anirudh.urlshortener.repository;

import com.Anirudh.urlshortener.model.ClickEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UrlMappingRepository extends JpaRepository<ClickEvent,Long> {
    ClickEvent findByShortCode(String shortcode);
}

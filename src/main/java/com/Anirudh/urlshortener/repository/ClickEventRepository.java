package com.Anirudh.urlshortener.repository;


import com.Anirudh.urlshortener.model.ClickEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClickEventRepository extends JpaRepository<ClickEvent,Long>{
    long countByShortCode(String shortCode);
}
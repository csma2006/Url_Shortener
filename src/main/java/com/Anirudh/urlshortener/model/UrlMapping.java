package com.Anirudh.urlshortener.model;
import jakarta.persistence.*;
@Entity
public class UrlMapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String shortCode;
    private String longUrl;
    public Long getId(){
        return id;
    }

    public void setId(Long id) {
        this.id = id;  
    }

    public String getShortCode() {
        return shortCode;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }
    public String getLongUrl(){
        return longUrl;
    }

    public void setLongUrl(String longUrl) {
        this.longUrl = longUrl;
    }
}

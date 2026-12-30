package com.Anirudh.urlshortener.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final RateLimitInterceptor limitInterceptor;
    public WebConfig(RateLimitInterceptor limitInterceptor){
        this.limitInterceptor = limitInterceptor;
    }
    @Override
    public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(limitInterceptor).addPathPatterns("/api/urls");
    }
}

package com.Anirudh.urlshortener.config;

import com.Anirudh.urlshortener.exception.RateLimitExceededException;
import com.Anirudh.urlshortener.utility.RateLimiter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
@Component
public class RateLimitInterceptor implements HandlerInterceptor{
    private final RateLimiter rateLimiter;
    public RateLimitInterceptor(RateLimiter rateLimiter){
        this.rateLimiter = rateLimiter;
    }
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,Object handler){
        String forwarded = request.getHeader("X-Forwarded-For");
        String ip = (forwarded != null && !forwarded.isBlank())
                ? forwarded.split(",")[0].trim()
                : request.getRemoteAddr();
        if(rateLimiter.allow(ip)){
            return true;
        }
        throw new RateLimitExceededException("Too Many Request please try later");
    }
}

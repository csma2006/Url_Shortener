package com.Anirudh.urlshortener.common;

import com.Anirudh.urlshortener.exception.RateLimitExceededException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.Anirudh.urlshortener.exception.UrlNotFoundException;

import java.util.Map;

import org.springframework.http.HttpStatus;

@RestControllerAdvice
public class GlobalExecptionHandler {
    @ExceptionHandler(UrlNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(UrlNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", ex.getMessage()));
    }
@ExceptionHandler(RateLimitExceededException.class)
    public ResponseEntity<Map<String,String>> handleRatelimit(RateLimitExceededException rx){
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(Map.of("error",rx.getMessage()));
}
}
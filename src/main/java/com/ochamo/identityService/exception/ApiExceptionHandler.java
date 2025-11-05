package com.ochamo.identityService.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class)
    ResponseEntity<Map<String,String>> bad(IllegalArgumentException ex){
        return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage()));
    }
    @ExceptionHandler(ConflictException.class)
    ResponseEntity<Map<String,String>> conflict(ConflictException ex){
        return ResponseEntity.status(409).body(Map.of("message", ex.getMessage()));
    }
    @ExceptionHandler(NotFoundException.class)
    ResponseEntity<Map<String,String>> nf(NotFoundException ex){
        return ResponseEntity.status(404).body(Map.of("message", ex.getMessage()));
    }
}

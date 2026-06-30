package org.example.cntt3_doanvietanh_hacathon_ai_de_04.security.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TokenMissingException.class)
    public ResponseEntity<Map<String, String>> handleTokenMissing(TokenMissingException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", "MISSING_TOKEN");
        errorResponse.put("message", ex.getMessage());

        return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(TokenInvalidException.class)
    public ResponseEntity<Map<String, String>> handleTokenInvalid(TokenInvalidException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", "INVALID_TOKEN");
        errorResponse.put("message", ex.getMessage());

        return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
    }
}
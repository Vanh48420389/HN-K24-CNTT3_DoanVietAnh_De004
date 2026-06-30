package org.example.cntt3_doanvietanh_hacathon_ai_de_04.security.exception;

public class TokenMissingException extends RuntimeException {
    public TokenMissingException(String message) {
        super(message);
    }
}
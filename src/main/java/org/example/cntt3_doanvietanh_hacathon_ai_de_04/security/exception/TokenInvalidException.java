package org.example.cntt3_doanvietanh_hacathon_ai_de_04.security.exception;

public class TokenInvalidException extends RuntimeException {
    public TokenInvalidException(String message) {
        super(message);
    }
}
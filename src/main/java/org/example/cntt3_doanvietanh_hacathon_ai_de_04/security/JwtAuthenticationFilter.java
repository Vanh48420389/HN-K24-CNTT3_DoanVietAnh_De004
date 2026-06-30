package org.example.cntt3_doanvietanh_hacathon_ai_de_04.security;

import org.example.cntt3_doanvietanh_hacathon_ai_de_04.exception.TokenInvalidException;
import org.example.cntt3_doanvietanh_hacathon_ai_de_04.exception.TokenMissingException;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final String SECRET_KEY = "rikkei_secret_key_super_secure_do_not_share";
    private final HandlerExceptionResolver exceptionResolver;

    // Inject bean HandlerExceptionResolver mặc định của Spring
    public JwtAuthenticationFilter(@Qualifier("handlerExceptionResolver") HandlerExceptionResolver exceptionResolver) {
        this.exceptionResolver = exceptionResolver;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        try {
            String authHeader = request.getHeader("Authorization");

            // Ném ngoại lệ nếu thiếu hoặc sai định dạng header
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                throw new TokenMissingException("Vui lòng cung cấp token");
            }

            String token = authHeader.substring(7);

            // Phân giải JWT - Nếu token hết hạn hoặc sai chữ ký, thư viện jjwt sẽ tự ném ra RuntimeException
            String username = Jwts.parser()
                    .setSigningKey(SECRET_KEY)
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();

            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                // Logic set Authentication vào SecurityContext
            }

            filterChain.doFilter(request, response);

        } catch (TokenMissingException ex) {
            // Đẩy ngoại lệ lên ControllerAdvice
            exceptionResolver.resolveException(request, response, null, ex);
        } catch (ExpiredJwtException | MalformedJwtException ex) {
            // Đẩy lỗi JWT không hợp lệ/hết hạn lên ControllerAdvice
            exceptionResolver.resolveException(request, response, null, new TokenInvalidException("Token không hợp lệ hoặc đã hết hạn"));
        } catch (Exception ex) {
            // Bắt các lỗi không xác định khác
            exceptionResolver.resolveException(request, response, null, ex);
        }
    }
}
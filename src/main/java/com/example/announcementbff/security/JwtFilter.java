package com.example.announcementbff.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final String secretKey = "mysecretkey123456789";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String token = request.getHeader("Authorization");

        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);

            Claims claims = Jwts.parser()
                    .setSigningKey(Decoders.BASE64.decode("VmnZfyCc/UwGfzf6zpq2ck5P0ulz6cN9pt0LVdfk1TQ="))
                    .parseClaimsJws(token)
                    .getBody();

            request.setAttribute("userId", Long.valueOf(claims.getSubject()));
        }

        filterChain.doFilter(request, response);
    }
}

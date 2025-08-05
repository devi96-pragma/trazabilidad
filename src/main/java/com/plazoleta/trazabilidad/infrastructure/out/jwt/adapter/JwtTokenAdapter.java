package com.plazoleta.trazabilidad.infrastructure.out.jwt.adapter;

import com.plazoleta.trazabilidad.domain.api.ITokenServicePort;
import com.plazoleta.trazabilidad.infrastructure.out.jwt.configuration.JwtConfig;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class JwtTokenAdapter implements ITokenServicePort {

    private final JwtConfig jwtConfig;

    public JwtTokenAdapter(JwtConfig jwtConfig) {
        this.jwtConfig = jwtConfig;
    }

    @Override
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .setSigningKey(jwtConfig.getSecret().getBytes())
                    .parseClaimsJws(token);
            return true;
        } catch (ExpiredJwtException | UnsupportedJwtException | MalformedJwtException |
                 SignatureException | IllegalArgumentException e) {
            return false;
        }
    }
    @Override
    public String getUsernameFromToken(String token) {
        return parseToken(token).getBody().getSubject();
    }

    public List<GrantedAuthority> getAuthorities(String token) {
        Claims claims = parseToken(token).getBody();
        List<String> roles = (List<String>) claims.get("roles");
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                .collect(Collectors.toList());
    }

    private Jws<Claims> parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(jwtConfig.getSecret().getBytes())
                .build()
                .parseClaimsJws(token);
    }
    @Override
    public Mono<Long> getUserIdFromReactiveContext() {
        return ReactiveSecurityContextHolder.getContext()
                .map(context -> {
                    Authentication auth = context.getAuthentication();
                    if (auth != null && auth.getDetails() instanceof Map<?, ?> details) {
                        Object id = details.get("id");
                        if (id instanceof Long userId) {
                            return userId;
                        } else if (id instanceof Integer) {
                            return ((Integer) id).longValue(); // fallback
                        }
                    }
                    throw new IllegalStateException("No se pudo obtener el id del usuario autenticado (reactivo)");
                });
    }

    @Override
    public Long getUserIdFromToken(String token) {
        return parseToken(token).getBody().get("id", Long.class);
    }
}

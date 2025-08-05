package com.plazoleta.trazabilidad.infrastructure.out.jwt.filter;

import com.plazoleta.trazabilidad.infrastructure.out.jwt.adapter.JwtTokenAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextImpl;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Profile("!test")
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements WebFilter {

    private final JwtTokenAdapter jwtTokenAdapter;
    private static final String BEARER_PREFIX = "Bearer ";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();

        // Deja pasar Swagger sin autenticación
        if (path.startsWith("/swagger-ui") || path.startsWith("/v3/api-docs")) {
            return chain.filter(exchange);
        }

        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);

        if (authHeader != null && authHeader.startsWith(BEARER_PREFIX)) {
            String token = authHeader.substring(BEARER_PREFIX.length());

            if (jwtTokenAdapter.validateToken(token)) {
                String username = jwtTokenAdapter.getUsernameFromToken(token);
                var authorities = jwtTokenAdapter.getAuthorities(token);
                Long userId = jwtTokenAdapter.getUserIdFromToken(token);

                // Crea la autenticación para el SecurityContext
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(username, token, authorities);

                Map<String, Object> detalles = new HashMap<>();
                detalles.put("id", userId);
                auth.setDetails(detalles);

                // Pone la autenticación en el contexto reactivo
                SecurityContextImpl context = new SecurityContextImpl(auth);
                return chain.filter(exchange)
                        .contextWrite(ReactiveSecurityContextHolder.withSecurityContext(Mono.just(context)));
            }
        }
        // Si no hay token o no es válido, continúa sin contexto de seguridad
        return chain.filter(exchange);
    }
}

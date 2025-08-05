package com.plazoleta.trazabilidad.infrastructure.configuration.security;

import com.plazoleta.trazabilidad.infrastructure.out.jwt.filter.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

import static org.springframework.http.HttpMethod.GET;
import static org.springframework.http.HttpMethod.PATCH;

@Configuration
@EnableWebFluxSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtFilter;

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                // deshabilita CSRF, HTTP basic y form login
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)

                // registra tu WebFilter en el punto de autenticación
                .addFilterAt(jwtFilter, SecurityWebFiltersOrder.AUTHENTICATION)

                // reglas de autorización
                .authorizeExchange(exchanges -> exchanges
                        .pathMatchers(
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**",
                                "/v3/api-docs.yaml"
                        ).permitAll()
                        .pathMatchers(GET, "/trazabilidad/pedido/*").hasRole("CLIENTE")
                        .pathMatchers(GET, "/trazabilidad/pedidos/eficiencia").hasRole("PROPIETARIO")
                        .pathMatchers(GET, "/trazabilidad/ranking-empleados").hasRole("PROPIETARIO")
                        .anyExchange().authenticated()
                )
                .build();
    }
}
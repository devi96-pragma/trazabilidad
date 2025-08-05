package com.plazoleta.trazabilidad.domain.api;

import reactor.core.publisher.Mono;

public interface ITokenServicePort {
    boolean validateToken(String token);
    String getUsernameFromToken(String token);
    Long getUserIdFromToken(String token);
    Mono<Long> getUserIdFromReactiveContext();
}

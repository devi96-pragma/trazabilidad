package com.plazoleta.trazabilidad.application.handler;

import com.plazoleta.trazabilidad.application.dto.PedidoTiempoResponseDto;
import com.plazoleta.trazabilidad.application.dto.PedidoTrazabilidadResponseDto;
import com.plazoleta.trazabilidad.application.dto.RankingEmpleadoResponseDto;
import reactor.core.publisher.Flux;

public interface IPedidoTrazabilidadHandler {
    Flux<PedidoTrazabilidadResponseDto> consultarTrazabilidadPedido(Long idPedido);
    Flux<PedidoTiempoResponseDto> consultarPedidosEficiencia();
    Flux<RankingEmpleadoResponseDto> consultarRankingPorEmpleado();
}

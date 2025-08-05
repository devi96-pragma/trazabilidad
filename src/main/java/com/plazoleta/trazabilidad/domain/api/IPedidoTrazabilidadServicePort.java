package com.plazoleta.trazabilidad.domain.api;

import com.plazoleta.trazabilidad.domain.model.PedidoEstadoCambiadoEvento;
import com.plazoleta.trazabilidad.domain.model.PedidoTiempo;
import com.plazoleta.trazabilidad.domain.model.PedidoTrazabilidad;
import com.plazoleta.trazabilidad.domain.model.RankingEmpleado;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IPedidoTrazabilidadServicePort {
    Mono<Void> guardarEventoTrazabilidad(PedidoEstadoCambiadoEvento evento);
    Flux<PedidoTrazabilidad> consultarTrazabilidadPedido(Long idPedido);
    Flux<PedidoTiempo> consultarDuracionPedidos();
    Flux<RankingEmpleado> obtenerRankingPorEmpleado();
}

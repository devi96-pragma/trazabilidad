package com.plazoleta.trazabilidad.domain.spi;

import com.plazoleta.trazabilidad.domain.model.EstadoPedido;
import com.plazoleta.trazabilidad.domain.model.PedidoEstadoCambiadoEvento;
import com.plazoleta.trazabilidad.domain.model.PedidoTrazabilidad;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IPedidoTrazabilidadRepositoryPort {
    Mono<Void> guardarPedidoTrazabilidad(PedidoTrazabilidad pedido);
    Flux<PedidoTrazabilidad> findAllByIdPedidoAndIdCliente(Long idPedido, Long idCliente);
    Flux<PedidoTrazabilidad> findAllByEstadoIn(List<EstadoPedido> estados);
}

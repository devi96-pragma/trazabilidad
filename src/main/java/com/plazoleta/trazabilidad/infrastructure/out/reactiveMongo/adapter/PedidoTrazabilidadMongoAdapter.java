package com.plazoleta.trazabilidad.infrastructure.out.reactiveMongo.adapter;

import com.plazoleta.trazabilidad.domain.model.EstadoPedido;
import com.plazoleta.trazabilidad.domain.model.PedidoTrazabilidad;
import com.plazoleta.trazabilidad.domain.spi.IPedidoTrazabilidadRepositoryPort;
import com.plazoleta.trazabilidad.infrastructure.out.reactiveMongo.mapper.IPedidoTrazabilidadEntityMapper;
import com.plazoleta.trazabilidad.infrastructure.out.reactiveMongo.repository.IPedidoTrazabilidadMongoRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RequiredArgsConstructor
public class PedidoTrazabilidadMongoAdapter implements IPedidoTrazabilidadRepositoryPort {

    private final IPedidoTrazabilidadMongoRepository mongoRepository;
    private final IPedidoTrazabilidadEntityMapper mapper;
    @Override
    public Mono<Void> guardarPedidoTrazabilidad(PedidoTrazabilidad pedido) {
        return mongoRepository
                .save(mapper.toEntity(pedido))
                .then();
    }

    @Override
    public Flux<PedidoTrazabilidad> findAllByIdPedidoAndIdCliente(Long idPedido, Long idCliente) {
        return mongoRepository.findAllByIdPedidoAndIdClienteOrderByFechaAsc(idPedido, idCliente)
                .map(mapper::toDomain);
    }

    @Override
    public Flux<PedidoTrazabilidad> findAllByEstadoIn(List<EstadoPedido> estados) {
        return mongoRepository.findAllByEstadoIn(estados)
                .map(mapper::toDomain);
    }
}

package com.plazoleta.trazabilidad.infrastructure.out.reactiveMongo.repository;

import com.plazoleta.trazabilidad.domain.model.EstadoPedido;
import com.plazoleta.trazabilidad.infrastructure.out.reactiveMongo.entity.PedidoTrazabilidadEntity;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

import java.util.List;

public interface IPedidoTrazabilidadMongoRepository extends ReactiveMongoRepository<PedidoTrazabilidadEntity, String> {
    Flux<PedidoTrazabilidadEntity> findAllByIdPedidoAndIdClienteOrderByFechaAsc(Long idPedido, Long idCliente);
    Flux<PedidoTrazabilidadEntity> findAllByEstadoIn(List<EstadoPedido> estados);
}

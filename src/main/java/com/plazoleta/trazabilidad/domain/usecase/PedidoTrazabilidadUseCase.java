package com.plazoleta.trazabilidad.domain.usecase;

import com.plazoleta.trazabilidad.domain.api.IPedidoTrazabilidadServicePort;
import com.plazoleta.trazabilidad.domain.api.ITokenServicePort;
import com.plazoleta.trazabilidad.domain.exception.PedidoNoEncontradoException;
import com.plazoleta.trazabilidad.domain.model.*;
import com.plazoleta.trazabilidad.domain.spi.IPedidoTrazabilidadRepositoryPort;
import reactor.core.publisher.Flux;
import reactor.core.publisher.GroupedFlux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

import static com.plazoleta.trazabilidad.domain.constantes.Constantes.MensajesError.NO_EXISTEN_PEDIDOS_PARA_CLIENTE;

public class PedidoTrazabilidadUseCase implements IPedidoTrazabilidadServicePort {

    private final IPedidoTrazabilidadRepositoryPort repositoryPort;
    private ITokenServicePort tokenServicePort;

    public PedidoTrazabilidadUseCase(IPedidoTrazabilidadRepositoryPort repositoryPort,
                                     ITokenServicePort tokenServicePort) {
        this.repositoryPort = repositoryPort;
        this.tokenServicePort = tokenServicePort;
    }

    @Override
    public Mono<Void> guardarEventoTrazabilidad(PedidoEstadoCambiadoEvento evento) {
        PedidoTrazabilidad pedido = new PedidoTrazabilidad(
                evento.getIdPedido(),
                evento.getIdCliente(),
                evento.getIdEmpleado(),
                evento.getEstado(),
                evento.getFecha()
        );
        return repositoryPort.guardarPedidoTrazabilidad(pedido);
    }

    @Override
    public Flux<PedidoTrazabilidad> consultarTrazabilidadPedido(Long idPedido) {
        return tokenServicePort.getUserIdFromReactiveContext()
                .flatMapMany(
                        e -> repositoryPort.findAllByIdPedidoAndIdCliente(idPedido, e))
                .switchIfEmpty(Mono.error(
                        new PedidoNoEncontradoException(NO_EXISTEN_PEDIDOS_PARA_CLIENTE)
                ));
    }

    @Override
    public Flux<PedidoTiempo> consultarDuracionPedidos() {
        return repositoryPort.findAllByEstadoIn(List.of(EstadoPedido.PENDIENTE, EstadoPedido.ENTREGADO))
                .groupBy(PedidoTrazabilidad::getIdPedido)
                .flatMap(dupla ->
                        dupla.collectList()
                                .map(list -> calcularDuracionPedido(dupla.key(), list))
                )
                .filter(pedido -> pedido.getTiempo() != null); // solo los que tienen ambos estados
    }

    @Override
    public Flux<RankingEmpleado> obtenerRankingPorEmpleado() {
        return consultarDuracionPedidos()
                .filter(p -> p.getIdEmpleado() != null)
                .groupBy(PedidoTiempo::getIdEmpleado)
                .flatMap(this::calcularRankingEmpleado)
                .sort(Comparator.comparing(RankingEmpleado::getDuracionPromedio));
    }

    private Mono<RankingEmpleado> calcularRankingEmpleado(GroupedFlux<Long, PedidoTiempo> group) {
        return group.collectList().map(pedidos -> {
            Duration total = pedidos.stream()
                    .map(PedidoTiempo::getTiempo)
                    .reduce(Duration.ZERO, Duration::plus);
            Duration promedio = total.dividedBy(pedidos.size());
            return new RankingEmpleado(group.key(), promedio);
        });
    }

    private PedidoTiempo calcularDuracionPedido(Long idPedido, List<PedidoTrazabilidad> eventos) {
        LocalDateTime inicio = eventos.stream()
                .filter(e -> e.getEstado() == EstadoPedido.PENDIENTE)
                .map(PedidoTrazabilidad::getFecha)
                .findFirst()
                .orElse(null);

        PedidoTrazabilidad eventoEntregado = eventos.stream()
                .filter(e -> e.getEstado() == EstadoPedido.ENTREGADO)
                .findFirst()
                .orElse(null);

        LocalDateTime fin = (eventoEntregado != null) ? eventoEntregado.getFecha() : null;
        Long idEmpleado = (eventoEntregado != null) ? eventoEntregado.getIdEmpleado() : null;

        Duration duracion = (inicio != null && fin != null)
                ? Duration.between(inicio, fin)
                : null;

        return new PedidoTiempo(idPedido, idEmpleado, inicio, fin, duracion);
    }
}
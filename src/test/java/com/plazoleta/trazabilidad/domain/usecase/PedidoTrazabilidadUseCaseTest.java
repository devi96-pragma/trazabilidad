package com.plazoleta.trazabilidad.domain.usecase;

import com.plazoleta.trazabilidad.domain.api.ITokenServicePort;
import com.plazoleta.trazabilidad.domain.exception.PedidoNoEncontradoException;
import com.plazoleta.trazabilidad.domain.model.EstadoPedido;
import com.plazoleta.trazabilidad.domain.model.PedidoEstadoCambiadoEvento;
import com.plazoleta.trazabilidad.domain.model.PedidoTiempo;
import com.plazoleta.trazabilidad.domain.model.PedidoTrazabilidad;
import com.plazoleta.trazabilidad.domain.spi.IPedidoTrazabilidadRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.Duration;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PedidoTrazabilidadUseCaseTest {

    @Mock
    private IPedidoTrazabilidadRepositoryPort repositoryPort;

    @Mock
    private ITokenServicePort tokenServicePort;

    @InjectMocks
    private PedidoTrazabilidadUseCase useCase;

    private final PedidoEstadoCambiadoEvento evento = new PedidoEstadoCambiadoEvento(
            1L,        // idPedido
            5L,        // idCliente
            8L,        // idEmpleado
            EstadoPedido.ENTREGADO,
            LocalDateTime.of(2025, 8, 1, 10, 0)
    );

    @Test
    void guardarEventoTrazabilidad_delegatesToRepository() {
        // Arrange
        when(repositoryPort.guardarPedidoTrazabilidad(any()))
                .thenReturn(Mono.empty());

        // Act & Assert
        StepVerifier.create(useCase.guardarEventoTrazabilidad(evento))
                .verifyComplete();

        ArgumentCaptor<PedidoTrazabilidad> captor =
                ArgumentCaptor.forClass(PedidoTrazabilidad.class);
        verify(repositoryPort).guardarPedidoTrazabilidad(captor.capture());
        PedidoTrazabilidad saved = captor.getValue();
        assertThat(saved.getIdPedido()).isEqualTo(1L);
        assertThat(saved.getIdCliente()).isEqualTo(5L);
        assertThat(saved.getIdEmpleado()).isEqualTo(8L);
        assertThat(saved.getEstado()).isEqualTo(EstadoPedido.ENTREGADO);
        assertThat(saved.getFecha()).isEqualTo(evento.getFecha());
    }

    @Test
    void consultarTrazabilidadPedido_happyPath_emiteEventos() {
        // Arrange
        Long pedidoId = 1L, clienteId = 5L;
        PedidoTrazabilidad e1 = new PedidoTrazabilidad(pedidoId, clienteId, null, EstadoPedido.PENDIENTE, LocalDateTime.now());
        PedidoTrazabilidad e2 = new PedidoTrazabilidad(pedidoId, clienteId, 8L, EstadoPedido.ENTREGADO, LocalDateTime.now());
        when(tokenServicePort.getUserIdFromReactiveContext()).thenReturn(Mono.just(clienteId));
        when(repositoryPort.findAllByIdPedidoAndIdCliente(pedidoId, clienteId))
                .thenReturn(Flux.just(e1, e2));

        // Act & Assert
        StepVerifier.create(useCase.consultarTrazabilidadPedido(pedidoId))
                .expectNext(e1, e2)
                .verifyComplete();
    }

    @Test
    void consultarTrazabilidadPedido_noTienePedidos_emiteError() {
        // Arrange
        Long pedidoId = 1L, clienteId = 5L;
        when(tokenServicePort.getUserIdFromReactiveContext()).thenReturn(Mono.just(clienteId));
        when(repositoryPort.findAllByIdPedidoAndIdCliente(pedidoId, clienteId))
                .thenReturn(Flux.empty());

        // Act & Assert
        StepVerifier.create(useCase.consultarTrazabilidadPedido(pedidoId))
                .expectErrorMatches(throwable ->
                        throwable instanceof PedidoNoEncontradoException &&
                                throwable.getMessage().equals("No existen registros de trazabilidad para este pedido del cliente"))
                .verify();
    }

    @Test
    void consultarDuracionPedidos_calculaSoloConPendienteYEntregado() {
        // Arrange: dos pedidos, uno completo, otro incompleto
        LocalDateTime t0 = LocalDateTime.of(2025,8,1,9,0);
        LocalDateTime t1 = t0.plusMinutes(30);
        PedidoTrazabilidad a1 = new PedidoTrazabilidad(1L, 0L, null, EstadoPedido.PENDIENTE, t0);
        PedidoTrazabilidad a2 = new PedidoTrazabilidad(1L, 0L, 8L, EstadoPedido.ENTREGADO, t1);
        // incompleto: sin ENTREGADO
        PedidoTrazabilidad b1 = new PedidoTrazabilidad(2L, 0L, null, EstadoPedido.PENDIENTE, t0);

        when(repositoryPort.findAllByEstadoIn(anyList()))
                .thenReturn(Flux.just(a1, a2, b1));

        // Act & Assert
        StepVerifier.create(useCase.consultarDuracionPedidos())
                .assertNext(pt -> {
                    assertThat(pt.getIdPedido()).isEqualTo(1L);
                    assertThat(pt.getIdEmpleado()).isEqualTo(8L);
                    assertThat(pt.getFechaInicio()).isEqualTo(t0);
                    assertThat(pt.getFechaFin()).isEqualTo(t1);
                    assertThat(pt.getTiempo()).isEqualTo(Duration.between(t0, t1));
                })
                .verifyComplete();
    }

    @Test
    void obtenerRankingPorEmpleado_agrupaYOrdenaPorPromedio() {
        // Arrange: dos pedidos del mismo empleado con duraciones 10 y 20 minutos, otro de distinto empleado
        Duration d1 = Duration.ofMinutes(10);
        Duration d2 = Duration.ofMinutes(20);
        Duration d3 = Duration.ofMinutes(30);
        PedidoTiempo p1 = new PedidoTiempo(1L, 8L, null, null, d1);
        PedidoTiempo p2 = new PedidoTiempo(2L, 8L, null, null, d2);
        PedidoTiempo p3 = new PedidoTiempo(3L, 9L, null, null, d3);

        // Spy el use case para controlar consultarDuracionPedidos()
        PedidoTrazabilidadUseCase spyUseCase = Mockito.spy(useCase);
        doReturn(Flux.just(p1, p2, p3))
                .when(spyUseCase).consultarDuracionPedidos();

        // Act & Assert
        StepVerifier.create(spyUseCase.obtenerRankingPorEmpleado())
                .expectNextMatches(r -> r.getIdEmpleado().equals(8L) &&
                        r.getDuracionPromedio().equals(d1.plus(d2).dividedBy(2)))
                .expectNextMatches(r -> r.getIdEmpleado().equals(9L) &&
                        r.getDuracionPromedio().equals(d3))
                .verifyComplete();
    }
}
package com.plazoleta.trazabilidad.infrastructure.out.rabbimq.listener;


import com.plazoleta.trazabilidad.domain.api.IPedidoTrazabilidadServicePort;
import com.plazoleta.trazabilidad.domain.model.PedidoEstadoCambiadoEvento;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class PedidoEstadoCambiadoListener {

    private final IPedidoTrazabilidadServicePort trazabilidadService;

    @RabbitListener(queues = "pedidos.estado.cambiado.queue")
    public void recibir(PedidoEstadoCambiadoEvento evento) {
        trazabilidadService.guardarEventoTrazabilidad(evento).subscribe();
    }
}

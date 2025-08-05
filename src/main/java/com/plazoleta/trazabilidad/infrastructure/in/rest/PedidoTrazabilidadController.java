package com.plazoleta.trazabilidad.infrastructure.in.rest;

import com.plazoleta.trazabilidad.application.dto.PedidoTiempoResponseDto;
import com.plazoleta.trazabilidad.application.dto.PedidoTrazabilidadResponseDto;
import com.plazoleta.trazabilidad.application.dto.RankingEmpleadoResponseDto;
import com.plazoleta.trazabilidad.application.handler.IPedidoTrazabilidadHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/trazabilidad")
@RequiredArgsConstructor
public class PedidoTrazabilidadController {
    private final IPedidoTrazabilidadHandler handler;
    @GetMapping("/pedido/{idPedido}")
    public ResponseEntity<Flux<PedidoTrazabilidadResponseDto>> consultarTrazabilidadPedido(@PathVariable Long idPedido){
        return ResponseEntity.ok(handler.consultarTrazabilidadPedido(idPedido));
    }

    @GetMapping("/pedidos/eficiencia")
    public ResponseEntity<Flux<PedidoTiempoResponseDto>> consultarPedidosEficiencia() {
        return ResponseEntity.ok(handler.consultarPedidosEficiencia());
    }
    @GetMapping("/ranking-empleados")
    public ResponseEntity<Flux<RankingEmpleadoResponseDto>> obtenerRankingEmpleados() {
        return ResponseEntity.ok(handler.consultarRankingPorEmpleado());
    }
}

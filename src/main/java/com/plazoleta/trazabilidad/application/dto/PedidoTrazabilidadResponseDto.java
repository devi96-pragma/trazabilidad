package com.plazoleta.trazabilidad.application.dto;

import com.plazoleta.trazabilidad.domain.model.EstadoPedido;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PedidoTrazabilidadResponseDto {
    Long idPedido;
    Long idEmpleado;
    EstadoPedido estado;
    LocalDateTime fecha;
}

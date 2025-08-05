package com.plazoleta.trazabilidad.infrastructure.out.reactiveMongo.entity;

import com.plazoleta.trazabilidad.domain.model.EstadoPedido;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "pedido_trazabilidad")
@AllArgsConstructor
@NoArgsConstructor
public class PedidoTrazabilidadEntity {
    @Id
    private String id;
    Long idPedido;
    Long idCliente;
    Long idEmpleado;
    EstadoPedido estado;
    LocalDateTime fecha;
}

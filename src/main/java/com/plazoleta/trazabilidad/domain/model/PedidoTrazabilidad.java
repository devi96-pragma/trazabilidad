package com.plazoleta.trazabilidad.domain.model;

import java.time.LocalDateTime;

public class PedidoTrazabilidad {
    Long idPedido;
    Long idCliente;
    Long idEmpleado;
    EstadoPedido estado;
    LocalDateTime fecha;

    public PedidoTrazabilidad(Long idPedido, Long idCliente, Long idEmpleado, EstadoPedido estado, LocalDateTime fecha) {
        this.idPedido = idPedido;
        this.idEmpleado = idEmpleado;
        this.estado = estado;
        this.fecha = fecha;
        this.idCliente = idCliente;
    }
    public PedidoTrazabilidad(){}

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public Long getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Long idPedido) {
        this.idPedido = idPedido;
    }

    public Long getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}

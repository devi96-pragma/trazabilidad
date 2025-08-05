package com.plazoleta.trazabilidad.domain.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class PedidoTiempo {
    private Long idPedido;
    private Long idEmpleado;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private Duration tiempo;

    public PedidoTiempo(){}

    public PedidoTiempo(Long idPedido, Long idEmpleado, LocalDateTime fechaInicio, LocalDateTime fechaFin, Duration tiempo) {
        this.idPedido = idPedido;
        this.idEmpleado = idEmpleado;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.tiempo = tiempo;
    }

    public Long getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Long getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Long idPedido) {
        this.idPedido = idPedido;
    }

    public Duration getTiempo() {
        return tiempo;
    }

    public void setTiempo(Duration tiempo) {
        this.tiempo = tiempo;
    }
}

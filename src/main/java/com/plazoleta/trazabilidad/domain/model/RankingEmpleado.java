package com.plazoleta.trazabilidad.domain.model;

import java.time.Duration;

public class RankingEmpleado {
    private Long idEmpleado;
    private Duration duracionPromedio;
    public RankingEmpleado(){}
    public RankingEmpleado(Long idEmpleado, Duration duracionPromedio) {
        this.idEmpleado = idEmpleado;
        this.duracionPromedio = duracionPromedio;
    }

    public Long getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public Duration getDuracionPromedio() {
        return duracionPromedio;
    }

    public void setDuracionPromedio(Duration duracionPromedio) {
        this.duracionPromedio = duracionPromedio;
    }
}

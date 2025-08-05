package com.plazoleta.trazabilidad.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RankingEmpleadoResponseDto {
    private Long idEmpleado;
    private String duracionPromedio;
}
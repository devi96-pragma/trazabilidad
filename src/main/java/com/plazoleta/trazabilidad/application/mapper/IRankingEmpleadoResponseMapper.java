package com.plazoleta.trazabilidad.application.mapper;

import com.plazoleta.trazabilidad.application.dto.RankingEmpleadoResponseDto;
import com.plazoleta.trazabilidad.domain.model.RankingEmpleado;
import org.mapstruct.Mapper;

import java.time.Duration;

@Mapper(componentModel = "spring")
public interface IRankingEmpleadoResponseMapper {
    default RankingEmpleadoResponseDto toDto(RankingEmpleado ranking) {
        return new RankingEmpleadoResponseDto(
                ranking.getIdEmpleado(),
                formatDuration(ranking.getDuracionPromedio())
        );
    }

    default String formatDuration(Duration duration) {
        long minutes = duration.toMinutes();
        long seconds = duration.minusMinutes(minutes).getSeconds();
        return String.format("%02d:%02d", minutes, seconds);
    }
}
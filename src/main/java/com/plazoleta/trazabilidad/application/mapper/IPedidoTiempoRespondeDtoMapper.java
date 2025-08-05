package com.plazoleta.trazabilidad.application.mapper;

import com.plazoleta.trazabilidad.application.dto.PedidoTiempoResponseDto;
import com.plazoleta.trazabilidad.domain.model.PedidoTiempo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.Duration;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE,
        unmappedSourcePolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface IPedidoTiempoRespondeDtoMapper {
    @Mapping(target = "tiempo", expression = "java(formatDuration(tiempo.getTiempo()))")
    PedidoTiempoResponseDto toDto(PedidoTiempo tiempo);

    default String formatDuration(Duration duration) {
        long minutes = duration.toMinutes();
        long seconds = duration.minusMinutes(minutes).getSeconds();
        return String.format("%02d:%02d", minutes, seconds);
    }
}

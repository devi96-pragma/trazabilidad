package com.plazoleta.trazabilidad.application.mapper;

import com.plazoleta.trazabilidad.application.dto.PedidoTrazabilidadResponseDto;
import com.plazoleta.trazabilidad.domain.model.PedidoTrazabilidad;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE,
        unmappedSourcePolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface IPedidoTrazabilidadDtoMapper {
    PedidoTrazabilidadResponseDto toDto(PedidoTrazabilidad pedido);
}

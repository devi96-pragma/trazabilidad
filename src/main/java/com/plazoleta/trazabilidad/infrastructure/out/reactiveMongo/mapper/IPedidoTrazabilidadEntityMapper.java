package com.plazoleta.trazabilidad.infrastructure.out.reactiveMongo.mapper;

import com.plazoleta.trazabilidad.domain.model.PedidoTrazabilidad;
import com.plazoleta.trazabilidad.infrastructure.out.reactiveMongo.entity.PedidoTrazabilidadEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE,
        unmappedSourcePolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface IPedidoTrazabilidadEntityMapper {
    PedidoTrazabilidadEntity toEntity(PedidoTrazabilidad pedido);
    PedidoTrazabilidad toDomain(PedidoTrazabilidadEntity entidad);
}

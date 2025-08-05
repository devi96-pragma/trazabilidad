package com.plazoleta.trazabilidad.application.handler;

import com.plazoleta.trazabilidad.application.dto.PedidoTiempoResponseDto;
import com.plazoleta.trazabilidad.application.dto.PedidoTrazabilidadResponseDto;
import com.plazoleta.trazabilidad.application.dto.RankingEmpleadoResponseDto;
import com.plazoleta.trazabilidad.application.mapper.IPedidoTiempoRespondeDtoMapper;
import com.plazoleta.trazabilidad.application.mapper.IPedidoTrazabilidadDtoMapper;
import com.plazoleta.trazabilidad.application.mapper.IRankingEmpleadoResponseMapper;
import com.plazoleta.trazabilidad.domain.api.IPedidoTrazabilidadServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
@Transactional
public class PedidoTrazabilidadHandler implements IPedidoTrazabilidadHandler{
    private final IPedidoTrazabilidadServicePort servicePort;
    private final IPedidoTrazabilidadDtoMapper mapper;
    private final IPedidoTiempoRespondeDtoMapper mapperResponse;
    private final IRankingEmpleadoResponseMapper mapperRanking;

    @Override
    public Flux<PedidoTrazabilidadResponseDto> consultarTrazabilidadPedido(Long idPedido) {
        return servicePort.consultarTrazabilidadPedido(idPedido)
                .map(mapper::toDto);
    }

    @Override
    public Flux<PedidoTiempoResponseDto> consultarPedidosEficiencia() {
        return servicePort.consultarDuracionPedidos()
                .map(mapperResponse::toDto);
    }

    @Override
    public Flux<RankingEmpleadoResponseDto> consultarRankingPorEmpleado() {
        return servicePort.obtenerRankingPorEmpleado()
                .map(mapperRanking::toDto);
    }
}

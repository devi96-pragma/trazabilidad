package com.plazoleta.trazabilidad.infrastructure.configuration;

import com.plazoleta.trazabilidad.domain.api.IPedidoTrazabilidadServicePort;
import com.plazoleta.trazabilidad.domain.api.ITokenServicePort;
import com.plazoleta.trazabilidad.domain.spi.IPedidoTrazabilidadRepositoryPort;
import com.plazoleta.trazabilidad.domain.usecase.PedidoTrazabilidadUseCase;
import com.plazoleta.trazabilidad.infrastructure.out.reactiveMongo.adapter.PedidoTrazabilidadMongoAdapter;
import com.plazoleta.trazabilidad.infrastructure.out.reactiveMongo.mapper.IPedidoTrazabilidadEntityMapper;
import com.plazoleta.trazabilidad.infrastructure.out.reactiveMongo.repository.IPedidoTrazabilidadMongoRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {
    @Bean
    public IPedidoTrazabilidadServicePort pedidoTrazabilidadServicePort(
            IPedidoTrazabilidadRepositoryPort repositoryPort,
            ITokenServicePort tokenServicePort){
        return new PedidoTrazabilidadUseCase(repositoryPort,tokenServicePort);
    }
    @Bean
    public IPedidoTrazabilidadRepositoryPort pedidoTrazabilidadRepositoryPort(IPedidoTrazabilidadMongoRepository repository,
                                                                              IPedidoTrazabilidadEntityMapper mapper){
        return new PedidoTrazabilidadMongoAdapter(repository,mapper);
    }

}

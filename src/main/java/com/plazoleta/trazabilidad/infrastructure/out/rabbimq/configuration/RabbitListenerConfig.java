package com.plazoleta.trazabilidad.infrastructure.out.rabbimq.configuration;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitListenerConfig {
    public static final String EXCHANGE_PEDIDOS = "pedidos.exchange";
    public static final String QUEUE_ESTADO_CAMBIADO = "pedidos.estado.cambiado.queue";
    public static final String ROUTING_KEY_ESTADO_CAMBIADO = "pedido.estado.cambiado";

    @Bean
    public TopicExchange pedidosExchange() {
        return new TopicExchange(EXCHANGE_PEDIDOS);
    }

    @Bean
    public Queue pedidosEstadoCambiadoQueue() {
        return new Queue(QUEUE_ESTADO_CAMBIADO, true);
    }

    @Bean
    public Binding bindingPedidosEstadoCambiado(Queue pedidosEstadoCambiadoQueue,
                                                TopicExchange pedidosExchange) {
        return BindingBuilder
                .bind(pedidosEstadoCambiadoQueue)
                .to(pedidosExchange)
                .with(ROUTING_KEY_ESTADO_CAMBIADO);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}

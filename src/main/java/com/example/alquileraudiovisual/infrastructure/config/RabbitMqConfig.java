package com.example.alquileraudiovisual.infrastructure.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    @Value("${app.rabbitmq.exchange:alquiler.exchange}")
    private String exchangeName;

    @Value("${app.rabbitmq.queue.eventos:alquiler.eventos.queue}")
    private String queueName;

    @Value("${app.rabbitmq.routing-key.eventos:alquiler.evento}")
    private String routingKey;

    @Bean
    public Queue alquilerEventosQueue() {
        return new Queue(queueName, true);
    }

    @Bean
    public DirectExchange alquilerExchange() {
        return new DirectExchange(exchangeName);
    }

    @Bean
    public Binding alquilerBinding(Queue alquilerEventosQueue, DirectExchange alquilerExchange) {
        return BindingBuilder.bind(alquilerEventosQueue).to(alquilerExchange).with(routingKey);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter jsonMessageConverter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(jsonMessageConverter);
        return template;
    }
}
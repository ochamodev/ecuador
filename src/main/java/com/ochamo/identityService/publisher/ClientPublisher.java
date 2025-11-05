package com.ochamo.identityService.publisher;

import com.ochamo.identityService.api.client.dto.ClientRes;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClientPublisher {
    private final RabbitTemplate rabbit;
    @Value("${app.rabbit.exchange}") String exchange;
    @Value("${app.rabbit.routing-created}") String routingCreated;
    @Value("${app.rabbit.routing-updated}") String routingUpdated;

    public void publishCreated(ClientRes dto){ rabbit.convertAndSend(exchange, routingCreated, dto); }
    public void publishUpdated(ClientRes dto){ rabbit.convertAndSend(exchange, routingUpdated, dto); }
}

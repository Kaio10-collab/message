package com.send.message.gateway.impl;

import com.send.message.config.RabbitMQConfig;
import com.send.message.entity.Message;
import com.send.message.gateway.MessageGateway;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RabbitMQProducer implements MessageGateway {

    private final RabbitTemplate rabbitTemplate;

    @Override
    public void send(Message message) {
        log.info("Sending message to queue: {}", message);

        rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE_NAME, message);

        log.info("Message sent successfully!");
    }
}

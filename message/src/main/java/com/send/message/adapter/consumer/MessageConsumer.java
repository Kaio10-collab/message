package com.send.message.adapter.consumer;

import com.send.message.config.RabbitMQConfig;
import com.send.message.entity.Message;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class MessageConsumer {

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void receiveMessage(Message message) {
        log.info("------------------------------------------------------------------");
        log.info(">>> CONSUMER: RECEIVED MESSAGE <<<");
        log.info("Content: {}", message.content());
        log.info("Timestamp (Producer Time): {}", message.timestamp());
        log.info("------------------------------------------------------------------");
    }
}

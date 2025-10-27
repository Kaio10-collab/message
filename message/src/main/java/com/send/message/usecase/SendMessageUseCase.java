package com.send.message.usecase;

import com.send.message.entity.Message;
import com.send.message.gateway.MessageGateway;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class SendMessageUseCase {

    private final MessageGateway messageGateway;

    public void execute(String content) {
        log.info("Starting SendMessageUseCase for content: '{}'", content);

        Message message = new Message(content, LocalDateTime.now());

        log.debug("Domain Message created: {}", message);

        messageGateway.send(message);

        log.info("SendMessageUseCase finished. Message delegated to Gateway.");
    }
}

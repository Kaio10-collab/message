package com.send.message.adapter.controller;

import com.send.message.adapter.controller.request.SendMessageRequest;
import com.send.message.usecase.SendMessageUseCase;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@AllArgsConstructor
public class MessageController {

    private final SendMessageUseCase sendMessageUseCase;

    @PostMapping("/send-message")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String sendMessage(@RequestBody SendMessageRequest request) {
        log.info("Controller received request to send message with content: '{}'", request.getContent());

        sendMessageUseCase.execute(request.getContent());

        return "Message processing accepted. Check consumer logs for final delivery.";
    }
}

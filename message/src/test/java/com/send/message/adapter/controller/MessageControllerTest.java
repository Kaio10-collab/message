package com.send.message.adapter.controller;

import com.send.message.adapter.controller.request.SendMessageRequest;
import com.send.message.usecase.SendMessageUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class MessageControllerTest {

    @Mock
    private SendMessageUseCase sendMessageUseCase;
    private MessageController messageController;

    @BeforeEach
    void setUp() {
        messageController = new MessageController(sendMessageUseCase);
    }

    @Test
    @DisplayName("Should call UseCase with correct content")
    void shouldCallUseCaseWithCorrectContent() {
        var testContent = "Message for Unit Test";
        SendMessageRequest request = new SendMessageRequest(testContent);

        var response = messageController.sendMessage(request);

        verify(sendMessageUseCase, times(1)).execute(testContent);
        assertEquals("Message processing accepted. Check consumer logs for final delivery.", response,
                "A mensagem de retorno do Controller deve ser a esperada.");
    }
}

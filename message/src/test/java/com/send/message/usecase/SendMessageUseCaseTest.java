package com.send.message.usecase;

import com.send.message.entity.Message;
import com.send.message.gateway.MessageGateway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class SendMessageUseCaseTest {

    @Mock
    private MessageGateway messageGateway;
    private SendMessageUseCase sendMessageUseCase;

    @BeforeEach
    void setUp() {
        sendMessageUseCase = new SendMessageUseCase(messageGateway);
    }

    @Test
    @DisplayName("Should create Message and call gateway send")
    void shouldCreateMessageAndCallGatewaySend() {
        var testContent = "Test Message Content";
        sendMessageUseCase.execute(testContent);

        ArgumentCaptor<Message> messageCaptor = ArgumentCaptor.forClass(Message.class);

        verify(messageGateway, times(1)).send(messageCaptor.capture());

        var capturedMessage = messageCaptor.getValue();

        assertEquals(testContent, capturedMessage.content(),
                "O conteúdo da mensagem criada deve ser igual ao conteúdo de entrada.");
        assertNotNull(capturedMessage.timestamp(),
                "O timestamp da mensagem não deve ser nulo.");
        assertEquals(LocalDateTime.class, capturedMessage.timestamp().getClass());
    }
}

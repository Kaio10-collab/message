package com.send.message.gateway;

import com.send.message.entity.Message;

public interface MessageGateway {
    void send(Message message);
}

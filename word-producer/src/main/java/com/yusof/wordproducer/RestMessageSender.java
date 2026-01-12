package com.yusof.wordproducer;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.transport", havingValue = "rest")
public class RestMessageSender implements MessageSender {
    private final ConsumerClient client;

    @Override
    public void send(MessageDTO dto) {
        client.send(dto);
    }
}
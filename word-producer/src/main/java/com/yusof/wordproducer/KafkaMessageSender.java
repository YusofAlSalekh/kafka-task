package com.yusof.wordproducer;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.transport", havingValue = "kafka", matchIfMissing = true)
public class KafkaMessageSender implements MessageSender {
    private final KafkaTemplate<String, MessageDTO> kafkaTemplate;
    private final ProducerProperties properties;

    @Override
    public void send(MessageDTO dto) {
        kafkaTemplate.send(properties.getTopic(), dto);
    }
}

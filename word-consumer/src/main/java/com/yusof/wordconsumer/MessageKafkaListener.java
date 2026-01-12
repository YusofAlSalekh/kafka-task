package com.yusof.wordconsumer;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "app.transport", havingValue = "kafka", matchIfMissing = true)
@RequiredArgsConstructor
public class MessageKafkaListener {
    private final MessageService messageService;

    @KafkaListener(topics = "${app.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void onMessage(MessageDTO messageDTO) {
        messageService.store(messageDTO.word());
    }
}

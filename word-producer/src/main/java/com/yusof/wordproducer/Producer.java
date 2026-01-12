package com.yusof.wordproducer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class Producer {
    private final MessageGenerator messageGenerator;
    private final MessageSender messageSender;
    private final ProducerProperties producerProperties;

    @Scheduled(fixedDelayString = "${app.sendDelayMs}")
    public void tick() {
        String word = messageGenerator.generateMessage(producerProperties.getMaxLength());
        messageSender.send(new MessageDTO(word));
        log.info("Sent word: {}", word);
    }
}

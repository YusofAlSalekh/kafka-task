package com.yusof.wordproducer;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "app")
public class ProducerProperties {
    private String transport = "kafka";
    private long sendDelayMs = 3000;
    private String topic = "words";
    private String consumerApiUrl = "http://localhost:8082";
    private int maxLength = 100;
}

package com.yusof.wordproducer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@EnableFeignClients
@SpringBootApplication
public class WordProducerApplication {
    public static void main(String[] args) {
        SpringApplication.run(WordProducerApplication.class, args);
    }
}

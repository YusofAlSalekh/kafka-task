package com.yusof.wordproducer;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class MessageGenerator {
    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
    private final Random random = new Random();

    public String generateMessage(int maxLength) {
        int length = 1 + random.nextInt(Math.max(1, maxLength));

        StringBuilder stringBuilder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            stringBuilder.append(ALPHABET.charAt(random.nextInt(ALPHABET.length())));
        }
        return stringBuilder.toString();
    }
}

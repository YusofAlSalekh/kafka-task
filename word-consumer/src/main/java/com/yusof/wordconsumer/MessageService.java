package com.yusof.wordconsumer;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@RequiredArgsConstructor
@Service
public class MessageService {
    private final MessageRepository repository;

    public void store(String word) {
        if (word == null) {
            return;
        }

        String trimmed = word.trim();
        if (trimmed.isEmpty()) {
            return;
        }

        if (trimmed.length() > 100) {
            trimmed = trimmed.substring(0, 100);
        }

        repository.save(new MessageModel(trimmed, Instant.now()));
    }
}

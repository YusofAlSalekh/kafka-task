package com.yusof.wordconsumer;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.transport", havingValue = "rest")
public class MessageController {
    private final MessageService messageService;

    @PostMapping("/message")
    public ResponseEntity<Void> receiveMessage(@RequestBody MessageDTO messageDTO) {
        messageService.store(messageDTO.word());
        return ResponseEntity.accepted().build();
    }
}

package com.yusof.wordproducer;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "consumerClient", url = "${app.consumerApiUrl}")
public interface ConsumerClient {
    @PostMapping("/api/message")
    void send(@RequestBody MessageDTO dto);
}

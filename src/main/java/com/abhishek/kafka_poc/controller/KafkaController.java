package com.abhishek.kafka_poc.controller;

import com.abhishek.kafka_poc.common.Producer;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
@AllArgsConstructor
public class KafkaController {

    private Producer producer;

    @PostMapping("/send")
    public void sendMessageToKafka(@RequestBody String message) {
        producer.sendMessage(message);
    }
}

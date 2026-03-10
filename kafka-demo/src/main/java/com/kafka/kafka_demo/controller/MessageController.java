package com.kafka.kafka_demo.controller;

import com.kafka.kafka_demo.dto.MessageRequest;
import com.kafka.kafka_demo.service.KafkaProducerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
@Slf4j
public class MessageController {

    @Autowired
    KafkaProducerService kafkaProducerService;

    @PostMapping("/send")
    public String SendMessage(@RequestBody MessageRequest request) {
        kafkaProducerService.sendMessage(request);

        return "Message sent to Kafka";
    }
}

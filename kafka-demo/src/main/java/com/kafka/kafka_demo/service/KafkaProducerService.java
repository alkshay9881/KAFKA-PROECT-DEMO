package com.kafka.kafka_demo.service;

import com.kafka.kafka_demo.dto.MessageRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(MessageRequest request) {

        log.info("Sending message: {}", request);

        kafkaTemplate.send("test-topic", request);

    }
}
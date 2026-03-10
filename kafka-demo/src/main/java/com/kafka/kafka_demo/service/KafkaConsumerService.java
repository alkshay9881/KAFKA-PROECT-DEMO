package com.kafka.kafka_demo.service;

import com.kafka.kafka_demo.dto.MessageRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class KafkaConsumerService {


    @KafkaListener(
            topics = "test-topic",
            groupId = "kafka-demo-group"
    )
    public void consume(MessageRequest message) {

        log.info("Received message from Kafka: {}", message);

        // process message
    }
}

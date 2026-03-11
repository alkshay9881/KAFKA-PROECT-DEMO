package com.kafka.kafka_demo.service;

import com.kafka.kafka_demo.dto.MessageRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumerService {

    @KafkaListener(
            topics = "test-topic",
            groupId = "kafka-demo-group"
    )
    public void consume1(ConsumerRecord<String, MessageRequest> record) {

        log.info("Message received from Kafka - consume1");


        log.info("Message: {}", record.value());

    }


    @KafkaListener(
            topics = "test-topic",
            groupId = "kafka-demo-group"
    )
    public void consume2(ConsumerRecord<String, MessageRequest> record) {

        log.info("Message received from Kafka - consume2");


        log.info("Message: {}", record.value());

    }

    @KafkaListener(
            topics = "test-topic",
            groupId = "kafka-demo-group"
    )
    public void consume3(ConsumerRecord<String, MessageRequest> record) {

        log.info("Message received from Kafka - consume3");


        log.info("Message: {}", record.value());

    }

    public void consume4(ConsumerRecord<String, MessageRequest> record) {

        log.info("Message received from Kafka - consume3");


        log.info("Message: {}", record.value());

    }
}
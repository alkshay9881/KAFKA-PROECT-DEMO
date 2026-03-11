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

        log.info("Starting to send messages");

        for (int i = 0; i < 2000; i++) {

            kafkaTemplate.send("test-topic", request)
                    .whenComplete((result, ex) -> {

                        if (ex == null) {

                            log.info("Message sent successfully");
                            log.info("Topic: {}", result.getRecordMetadata().topic());
                            log.info("Partition: {}", result.getRecordMetadata().partition());
                            log.info("Offset: {}", result.getRecordMetadata().offset());

                        } else {

                            log.error("Error sending message", ex);

                        }
                    });

        }

    }
}
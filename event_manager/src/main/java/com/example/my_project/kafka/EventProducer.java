package com.example.my_project.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.example.my_project.dto.kafka.EventChangeMessage;
import com.example.my_project.exeption.KafkaException;

@Component
public class EventProducer {
    private static final Logger log = LoggerFactory.getLogger(EventProducer.class);
    private static final String TOPIC = "event-changes";

    private final KafkaTemplate<String, EventChangeMessage> kafkaTemplate;

    public EventProducer(KafkaTemplate<String, EventChangeMessage> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEventChange(EventChangeMessage message) {
        try {
            kafkaTemplate.send(TOPIC, message);
            log.info("Sent event change to Kafka for eventId: {}", message.getEventId());
        } catch (KafkaException e) {
            log.error("Failed to send event change to Kafka for eventId: {}", message.getEventId(), e);
        }
    }
}

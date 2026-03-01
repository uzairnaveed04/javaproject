package com.parking.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ParkingProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public ParkingProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEntryEvent(String message) {
        kafkaTemplate.send("parking-entry-topic", message);
    }

    public void sendExitEvent(String message) {
        kafkaTemplate.send("parking-exit-topic", message);
    }
}
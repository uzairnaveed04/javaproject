package com.parking.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ParkingConsumer {

    @KafkaListener(topics = "parking-entry-topic", groupId = "parking-group")
    public void listenEntry(String message) {
        System.out.println("ENTRY EVENT RECEIVED: " + message);
    }

    @KafkaListener(topics = "parking-exit-topic", groupId = "parking-group")
    public void listenExit(String message) {
        System.out.println("EXIT EVENT RECEIVED: " + message);
    }
}
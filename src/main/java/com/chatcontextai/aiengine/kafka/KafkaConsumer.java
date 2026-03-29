package com.chatcontextai.aiengine.kafka;

import jakarta.annotation.PostConstruct;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;


@Component
public class KafkaConsumer {

    @KafkaListener(topics = "message-events", groupId = "ai-engine-group")
    public void listen(String message) {
        System.out.println("received chat message: " + message);
    }

    @PostConstruct
    public void init() {
        System.out.println("consumer is loaded");
    }
}


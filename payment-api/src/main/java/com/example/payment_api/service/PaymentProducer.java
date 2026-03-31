package com.example.payment_api.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.payment_api.model.PaymentEvent;

@Service //This tells Spring: Register this class as a bean, Without it, Spring doesn't create the object automatically.
public class PaymentProducer {

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public PaymentProducer(KafkaTemplate<String, PaymentEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendPaymentEvent(PaymentEvent event) {
        kafkaTemplate.send("payment-events", event);
    }
}
// Why this exists
// This class publishes events to Kafka.
// Without it:
// API receives request
// BUT nothing goes to Kafka

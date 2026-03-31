package com.example.fraud_service.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.example.fraud_service.model.PaymentEvent;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class FraudConsumer {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    private ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "payment-events", groupId = "fraud-group")
    public void listen(String message) throws Exception {

        PaymentEvent event = objectMapper.readValue(message, PaymentEvent.class);

        System.out.println("Received Payment Event");
        System.out.println("Payment ID: " + event.getPaymentId());
        System.out.println("Amount: " + event.getAmount());

        boolean isFraud = false;

        if(event.getAmount() > 10000){
            isFraud = true;
            System.out.println("⚠️ Potential Fraud Detected");
        }

        // update event
        event.setFraudChecked(true);
        event.setFraudulent(isFraud);

        String updatedEvent = objectMapper.writeValueAsString(event);

        // send to next topic
        kafkaTemplate.send(
                "fraud-checked-events",
                event.getPaymentId(),
                updatedEvent
        );

        System.out.println("Event forwarded to fraud-checked-events");
    }
}


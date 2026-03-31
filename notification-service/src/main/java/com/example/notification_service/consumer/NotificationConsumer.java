// package com.example.notification_service.consumer;

// import org.springframework.kafka.annotation.KafkaListener;
// import org.springframework.stereotype.Component;

// @Component
// public class NotificationConsumer {

//     @KafkaListener(topics = "payment-events", groupId = "notification-group")
//     public void listen(String message) {

//         System.out.println("Sending notification for payment: " + message);

//     }
    
// }
package com.example.notification_service.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.example.notification_service.model.PaymentEvent;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class NotificationConsumer {

    private ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "payment-completed-events", groupId = "notification-group")
    public void listen(String message) throws Exception {

        PaymentEvent event = objectMapper.readValue(message, PaymentEvent.class);

        System.out.println("Notification Service Received Event");

        if("COMPLETED".equals(event.getStatus())){

            System.out.println("Sending SUCCESS notification");
            System.out.println("Payment ID: " + event.getPaymentId());

        } else if("REJECTED".equals(event.getStatus())){

            System.out.println("Sending FAILURE notification");
            System.out.println("Payment ID: " + event.getPaymentId());

        }

    }
}

// package com.example.payment_service.consumer;
// import org.springframework.kafka.annotation.KafkaListener;
// import org.springframework.stereotype.Component;

// @Component
// public class PaymentConsumer {
//     @KafkaListener(topics = "payment-events", groupId = "payment-group")
//     public void listen(String message) {

//         System.out.println("Processing payment: " + message);

//     }
// }
package com.example.payment_service.consumer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.example.payment_service.model.PaymentEvent;
import com.example.payment_service.service.PaymentService;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class PaymentConsumer {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    @Autowired
    private PaymentService paymentService;

    private ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "fraud-checked-events", groupId = "payment-group")
    public void listen(String message) throws Exception {

        PaymentEvent event = objectMapper.readValue(message, PaymentEvent.class);

        System.out.println("Received fraud checked event");
        System.out.println("Payment ID: " + event.getPaymentId());
        String paymentId=event.getPaymentId();
        Double amount=event.getAmount();
        Boolean isFraud=false;
        String userId=event.getUserId();
        String currency=event.getCurrency();

        if(event.isFraudulent()){

            System.out.println("Payment rejected due to fraud");

            event.setStatus("REJECTED");

        } else {

            System.out.println("Processing payment...");

            // simulate payment processing
            Thread.sleep(1000);

            event.setStatus("COMPLETED");
            isFraud=true;

            System.out.println("Payment processed successfully");
        }

        String updatedEvent = objectMapper.writeValueAsString(event);

        kafkaTemplate.send(
                "payment-completed-events",
                event.getPaymentId(),
                updatedEvent
        );

        System.out.println("Event forwarded to payment-completed-events");
        paymentService.processPayment(paymentId, amount, isFraud,userId,currency);
    }
}

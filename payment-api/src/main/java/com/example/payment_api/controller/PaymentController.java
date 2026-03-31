package com.example.payment_api.controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.payment_api.model.PaymentEvent;
import com.example.payment_api.service.PaymentProducer;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentProducer producer;

    public PaymentController(PaymentProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public String createPayment(@RequestBody PaymentEvent event) {

        producer.sendPaymentEvent(event);

        return "Payment event sent to Kafka";
    }

}

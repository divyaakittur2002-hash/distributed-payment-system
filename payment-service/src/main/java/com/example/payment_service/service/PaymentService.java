package com.example.payment_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.payment_service.entity.Payment;
import com.example.payment_service.repository.PaymentRepository;


 
@Service
public class PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;
    public void processPayment(String paymentId, double amount, boolean isFraud,String userId,String currency) {

        Payment payment = new Payment();
        payment.setPaymentId(paymentId);
        payment.setAmount(amount);
        payment.setUserId(userId);
        payment.setCurrency(currency);

        if (isFraud) {
            payment.setStatus("SUCCESS");
        } else {
            payment.setStatus("FAILED");
        }
        if (paymentRepository.existsById(payment.getPaymentId())) {
            return; // ignore duplicate
        }
        paymentRepository.save(payment);

        System.out.println("✅ Payment saved to DB: " + paymentId);
    }
    
}

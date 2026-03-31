package com.example.payment_api.model;


public class PaymentEvent {

    private String paymentId;
    private String userId;
    private double amount;
    private String currency;

    private boolean fraudChecked;
    private boolean fraudulent;

    private String status;

    public PaymentEvent(){}

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public boolean isFraudChecked() {
        return fraudChecked;
    }

    public void setFraudChecked(boolean fraudChecked) {
        this.fraudChecked = fraudChecked;
    }

    public boolean isFraudulent() {
        return fraudulent;
    }

    public void setFraudulent(boolean fraudulent) {
        this.fraudulent = fraudulent;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}



// Why this file exists
// Kafka sends messages, and we need a data structure representing a payment event.
// Example event:
// {
//   "paymentId":"P123",
//   "userId":"U1",
//   "amount":1500,
//   "currency":"INR"
// }


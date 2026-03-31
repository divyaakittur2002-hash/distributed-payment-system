Distributed Payment Processing & Fraud Detection System


Overview:
A distributed microservices-based payment processing system that handles transaction ingestion, fraud detection, and event-driven processing using Kafka. The system simulates real-world fintech workflows with rule-based fraud detection and scalable architecture.

Tech-Stack:
Java + Spring Boot
Apache Kafka (event streaming)
PostgreSQL (persistent storage)
Docker (containerization)
JPA/Hibernate (ORM)

Features:
Event-driven architecture using Kafka   
Idempotent Kafka producer configuration  
Real-time transaction processing   
Scalable microservice design  

How to Run:
1. Clone repo
2. Run: docker-compose up --build
3. Hit API:
   POST /payments

Sample Request:
{
  "paymentId": "P60495",
  "userId": "U2",
  "amount": 100,
  "currency": "INR"
}

Future Improvements
Add ML-based fraud detection
Introduce Redis for caching
Add retry + DLQ mechanism
Add API Gateway
Add authentication (JWT)
Add Rule-based Fraud Detection with basic backend Analytics

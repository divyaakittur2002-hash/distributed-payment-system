# 💳 Distributed Payment Processing & Fraud Detection System

## 📌 Overview
A distributed microservices-based payment processing system that handles transaction ingestion, fraud detection, and event-driven processing using Kafka.

This system simulates real-world fintech workflows with basic fraud detection and a scalable architecture.

---

## 🛠️ Tech Stack

- **Java + Spring Boot**
- **Apache Kafka** (Event Streaming)
- **PostgreSQL** (Persistent Storage)
- **Docker** (Containerization)
- **JPA/Hibernate** (ORM)

---

## 🚀 Features

- ✔ Event-driven architecture using Kafka  
- ✔ Idempotent Kafka producer configuration  
- ✔ Real-time transaction processing  
- ✔ Scalable microservice design  

---

## ⚙️ How to Run

```bash
# Clone the repository
git clone <your-repo-url>

# Navigate into the project
cd payment-system

# Run all services
docker-compose up --build

# Classwork 5: Event-Driven Architecture with Kafka

## Activity: Spring Cloud Stream with Apache Kafka

This project demonstrates event-driven microservices using Kafka messaging.

## Architecture
```
â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”     Kafka Topic      â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”
â”‚  Producer Serviceâ”‚ â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â–¶â”‚ Consumer Service â”‚
â”‚     (REST API)   â”‚    orders-topic       â”‚   (Event Handler)â”‚
â”‚     Port: 8085   â”‚                       â”‚     Port: 8086   â”‚
â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜                       â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜
                          â”‚
                    â”Œâ”€â”€â”€â”€â”€â–¼â”€â”€â”€â”€â”€â”
                    â”‚   Kafka   â”‚
                    â”‚   Broker  â”‚
                    â”‚   :9092   â”‚
                    â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜
```

## Services
| Service | Port | Description |
|---------|------|-------------|
| producer-service | 8085 | REST API to publish orders |
| consumer-service | 8086 | Consumes and processes orders |

## Prerequisites
- Docker & Docker Compose
- Java 17+

## How to Run

### 1. Start Kafka Infrastructure
```bash
docker-compose up -d
```

### 2. Start Producer Service
```bash
cd producer-service
mvn spring-boot:run
```

### 3. Start Consumer Service
```bash
cd consumer-service
mvn spring-boot:run
```

## Testing
### Publish an Order
```bash
curl -X POST http://localhost:8085/api/orders/publish \
  -H "Content-Type: application/json" \
  -d '{"productName":"Laptop","price":999.99,"quantity":2,"customerId":"CUST-001"}'
```

### Publish Random Order
```bash
curl http://localhost:8085/api/orders/publish/random
```

Check the consumer-service console for received messages.

## Key Concepts
- **StreamBridge**: For on-demand message publishing
- **Consumer<T>**: Functional interface for consuming messages
- **Spring Cloud Stream**: Abstraction over Kafka

## Author
Youssef soukri - EMSI 2025

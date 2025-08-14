# Kafka Producer & Consumer Demo

This project demonstrates a **Spring Boot Kafka Producer and Consumer** application with **retry and Dead Letter Topic (DLT)** handling. Messages are sent as Java objects (`Order`) and processed with retries. Failed messages are routed to a DLT for further inspection.

---

## Features

- Kafka Producer sending `Order` objects.
- Kafka Consumer receiving messages from multiple partitions.
- Automatic retry using `@RetryableTopic`.
- Dead Letter Topic (DLT) handling for failed messages.
- Partitioned topic handling (3 partitions in this example).
- Scheduled message sending for testing.
- Spring Boot + Java 19.

---

## Technologies Used

- Java 19
- Spring Boot 3.x
- Spring Kafka
- Apache Kafka
- Maven
- Local Docker Kafka (optional for running Kafka & Zookeeper locally)

---

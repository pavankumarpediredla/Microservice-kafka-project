# 🚀 Apache Kafka Learning Guide with Spring Boot

> **Project Goal:** Learn Apache Kafka from scratch to an advanced level by building a real-world Event-Driven Microservices application using Spring Boot, Docker, and MySQL.

---

# 📖 Table of Contents

1. Introduction to Apache Kafka
2. Kafka Hierarchy
3. Core Components

    * Broker
    * Topic
    * Partition
    * Message
    * Producer
    * Consumer
    * Consumer Group
    * Offset
4. Kafka Architecture
5. Event Driven Architecture
6. Spring Boot + Kafka
7. Docker + Kafka
8. Kafka CLI Commands
9. Advanced Kafka Topics
10. Enterprise Best Practices
11. Interview Questions
12. Final Project

---

# 1. What is Apache Kafka?

## Definition

Apache Kafka is a **Distributed Event Streaming Platform** that allows multiple applications to communicate with each other **asynchronously** using events (messages).

Instead of one application directly calling another, it sends an event to Kafka, and interested applications consume that event.

---

## Why Kafka?

Without Kafka:

```text
Order Service
      │
      ▼
Inventory Service
      │
      ▼
Payment Service
      │
      ▼
Notification Service
```

Problems:

* Tight Coupling
* Difficult to Scale
* Single Service Failure affects others
* Slow Response

---

With Kafka:

```text
                 Kafka

            +-------------+

Order Service ---> Kafka ---> Inventory Service
                   │
                   ├---------> Payment Service
                   │
                   ├---------> Notification Service
                   │
                   └---------> Analytics Service
```

Advantages

* Loose Coupling
* High Performance
* Scalable
* Fault Tolerant
* Asynchronous Communication

---

# 2. Kafka Hierarchy

```text
Apache Kafka
│
├── Cluster
│     │
│     ├── Broker
│     │      │
│     │      ├── Topic
│     │      │      │
│     │      │      ├── Partition
│     │      │      │      │
│     │      │      │      └── Messages
│     │      │      │
│     │      │      └── Offsets
│     │      │
│     │      └── Replication
│     │
│     └── Broker
│
├── Producer
│
├── Consumer
│
└── Consumer Group
```

---

# 3. Core Components

## 3.1 Producer

### Definition

A Producer is an application that sends messages to Kafka.

### Spring Boot

```java
KafkaTemplate<String, OrderCreatedEvent> 
```

Diagram

```text
Order Service

↓

Producer

↓

Kafka
```

---

## 3.2 Broker

### Definition

A Broker is a Kafka Server.

Every Broker stores Topics and Messages.

Diagram

```text
Kafka Cluster

┌───────────────────────┐
│ Broker 1              │
│                       │
│ order-topic           │
│ payment-topic         │
│ notification-topic    │
└───────────────────────┘
```

---

## 3.3 Topic

### Definition

A Topic is a logical channel where related messages are stored.

Think of it as a folder.

Example

```text
Kafka

├── order-topic

├── payment-topic

├── inventory-topic

└── notification-topic
```

---

## 3.4 Partition

### Definition

A Topic is divided into multiple Partitions.

Partitions allow Kafka to process data in parallel.

Diagram

```text
order-topic

├── Partition 0

├── Partition 1

├── Partition 2

└── Partition 3
```

---

## 3.5 Message

A Message is the actual event stored inside Kafka.

Example

```json
{
  "orderId":101,
  "customer":"Pavan",
  "product":"Pizza"
}
```

---

## 3.6 Offset

Every message inside a partition has an Offset.

Diagram

```text
Partition 0

Offset 0

Offset 1

Offset 2

Offset 3

Offset 4
```

Consumers remember the last processed Offset.

---

## 3.7 Consumer

A Consumer reads messages from Kafka.

Diagram

```text
Kafka

↓

Consumer

↓

Inventory Service
```

Spring Boot

```java
@KafkaListener
```

---

## 3.8 Consumer Group

Multiple Consumers can work together.

Diagram

```text
Inventory Group

├── Consumer 1

├── Consumer 2

└── Consumer 3
```

Kafka distributes messages automatically among consumers in the same group.

---

## 3.9 Key

Kafka uses a Key to determine which Partition receives a message.

Diagram

```text
Customer = Pavan

↓

Hash Function

↓

Partition 2
```

Same Key → Same Partition → Ordering Guaranteed

---

## 3.10 Replication

Kafka copies messages to multiple Brokers.

Diagram

```text
Broker 1

Leader

↓

Broker 2

Follower

↓

Broker 3

Follower
```

If one Broker fails, another continues serving data.

---

## 3.11 Cluster

A Kafka Cluster is a collection of Brokers.

Diagram

```text
Kafka Cluster

├── Broker 1

├── Broker 2

└── Broker 3
```

Clusters provide scalability and fault tolerance.

---

# 4. Complete Kafka Architecture

```text
                    Producer

                       │

                       ▼

               +----------------+

               |     Kafka      |

               +----------------+

                       │

       ┌───────────────┼───────────────┐

       ▼               ▼               ▼

 order-topic     payment-topic   inventory-topic

       │

       ▼

 ┌────────────────────────────┐

 │ Partition 0                │

 │ Offset 0                   │

 │ Offset 1                   │

 │ Offset 2                   │

 └────────────────────────────┘

       │

       ▼

 Consumer Group

       │

 ┌─────┴────────┐

 ▼              ▼

Consumer 1   Consumer 2
```

---

# 5. Event Driven Architecture

Traditional Communication

```text
Order Service

↓

Inventory Service

↓

Payment Service

↓

Notification Service
```

Event Driven Communication

```text
Order Service

↓

OrderCreatedEvent

↓

Kafka

├────────► Inventory Service

├────────► Payment Service

├────────► Notification Service

└────────► Analytics Service
```

---

# 6. Learning Roadmap

| Module                    | Status         |
| ------------------------- | -------------- |
| Kafka Basics              | ✅              |
| Docker Setup              | ✅              |
| Spring Boot Producer      | ✅              |
| Spring Boot Consumer      | ✅              |
| MySQL Integration         | ✅              |
| DTO & MapStruct           | ✅              |
| Validation                | ✅              |
| Event Design              | 🟡 In Progress |
| Topics                    | ⬜ Pending      |
| Partitions                | ⬜ Pending      |
| Producer Keys             | ⬜ Pending      |
| Consumer Groups           | ⬜ Pending      |
| Offsets                   | ⬜ Pending      |
| Retry                     | ⬜ Pending      |
| Dead Letter Topic         | ⬜ Pending      |
| Multiple Brokers          | ⬜ Pending      |
| Transactions              | ⬜ Pending      |
| Kafka Streams             | ⬜ Pending      |
| Monitoring                | ⬜ Pending      |
| Security                  | ⬜ Pending      |
| Production Best Practices | ⬜ Pending      |

---

# 🎯 Final Goal

Build a complete Event-Driven Microservices application.

```text
                  Angular UI

                      │

                      ▼

                API Gateway

                      │

                      ▼

               Order Service

                      │

               OrderCreatedEvent

                      │

                      ▼

                   Kafka

      ┌────────────┬─────────────┬─────────────┐

      ▼            ▼             ▼

 Inventory     Notification   Analytics

  Service         Service       Service

      │

      ▼

 Payment Service

      │

      ▼

 PaymentCompletedEvent

      │

      ▼

 Notification Service
```

---

# 📌 Notes

This README is a living document. As we progress through each Kafka topic, we will enrich it with:

* Concept explanations
* Spring Boot implementation
* Docker configuration
* Kafka CLI commands
* Real-world examples
* Best practices
* Common interview questions
* Troubleshooting tips

By the end of the project, this document will serve as both the project's documentation and a comprehensive Kafka study guide.

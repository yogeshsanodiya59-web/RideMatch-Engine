<div align="center">

# 🚖 RideMatch Engine

### A Distributed Backend Engine for Real-Time Driver Assignment

<img src="https://img.shields.io/badge/Java-21-red" />
<img src="https://img.shields.io/badge/Spring_Boot-3.x-green" />
<img src="https://img.shields.io/badge/Apache_Kafka-Event_Driven-black" />
<img src="https://img.shields.io/badge/Redis-GEO-red" />
<img src="https://img.shields.io/badge/Microservices-Architecture-blue" />

</div>

---

# 📌 Overview

RideMatch Engine is a backend-focused distributed system that demonstrates how modern ride-hailing platforms assign nearby drivers within seconds.

Instead of recreating an entire ride-booking application, this project focuses on solving the **driver matching problem** using scalable backend technologies and event-driven architecture.

The system uses **Redis GEO** for high-performance geospatial queries and **Apache Kafka** for asynchronous communication between microservices, enabling fast and loosely coupled driver assignment.

---

# ✨ Features

- 🚖 Create Ride Requests
- 📍 Real-Time Driver Location Storage
- 🌍 Geospatial Driver Search using Redis GEO
- ⚡ Event-Driven Driver Assignment
- 🔄 Kafka-based Service Communication
- 🏗️ Microservices Architecture
- 📦 REST APIs using Spring Boot
- ⚙️ Scalable and Loosely Coupled Design

---

# 🏛️ Architecture

```

                          +------------------+
                          |   API Gateway    |
                          +--------+---------+
                                   |
          +------------------------+------------------------+
          |                        |                        |
          ▼                        ▼                        ▼
 +----------------+      +----------------+      +----------------+
 | Ride Service   |      | Location       |      | Matching       |
 |                |      | Service        |      | Service        |
 +--------+-------+      +--------+-------+      +--------+-------+
          |                       |                       |
          ▼                       ▼                       ▼
       MySQL                 Redis GEO            Apache Kafka

```

---

# 🔄 Driver Assignment Flow

```

Passenger Requests Ride
        │
        ▼
API Gateway
        │
        ▼
Ride Service
        │
Publish RideRequested Event
        │
        ▼
Apache Kafka
        │
        ▼
Matching Service
        │
        ▼
Redis GEO Search
        │
        ▼
Nearest Driver Selected
        │
        ▼
RideAssigned Event
        │
        ▼
Ride Service Updates Ride Status

```

---

# 🛠️ Tech Stack

| Technology | Purpose |
|------------|---------|
| Java 21 | Programming Language |
| Spring Boot | Microservices |
| Spring Data JPA | Persistence Layer |
| MySQL | Ride Data |
| Apache Kafka | Event Streaming |
| Redis GEO | Driver Location & Geospatial Search |
| Maven | Dependency Management |

---

# 📡 Kafka Events

### RideRequested

```json
{
  "rideId": "RIDE101",
  "passengerId": "USER21",
  "pickupLatitude": 23.18,
  "pickupLongitude": 77.41
}
```

### RideAssigned

```json
{
  "rideId": "RIDE101",
  "driverId": "DRIVER87",
  "status": "ASSIGNED"
}
```

---

# 🌍 Redis GEO

The Location Service continuously updates driver coordinates inside Redis.

Matching Service performs fast nearest-driver lookups using Redis GEO commands, allowing driver assignment in milliseconds.

---

# 📂 Project Structure

```

RideMatch-Engine
│
├── api-gateway
├── ride-service
├── matching-service
├── location-service
├── common
├── docker
├── docs
└── README.md

```

---

# 🎯 What This Project Demonstrates

- Event-Driven Architecture
- Distributed Backend Design
- Kafka Producer & Consumer
- Redis GEO Indexing
- Geospatial Search
- Microservice Communication
- Asynchronous Processing
- Backend Scalability

---

# 🚀 Upcoming Features

- Driver Acceptance Timeout
- Smart Driver Ranking
- ETA Estimation
- Dynamic Surge Pricing
- Driver Notifications
- Wallet Service
- Saga Pattern
- Outbox Pattern
- Dead Letter Queue
- Prometheus Monitoring
- Grafana Dashboards
- Kubernetes Deployment

---


TestingPostMan
<img width="1917" height="1196" alt="image" src="https://github.com/user-attachments/assets/c6cbc2e9-491d-4d68-9a7b-144868e58921" />

<img width="1917" height="1196" alt="image" src="https://github.com/user-attachments/assets/04c2f020-c2da-4135-b4e0-c86f377b0c1d" />

<img width="1863" height="1197" alt="image" src="https://github.com/user-attachments/assets/1d2e134d-5f37-4694-bc14-ffc2590586ce" />


# 💡 Why This Project?

Most ride-hailing applications focus on the user interface.

RideMatch Engine focuses on the engineering challenges behind real-time driver assignment by leveraging distributed systems, event-driven communication, and geospatial indexing to build a scalable backend architecture.

---

## ⭐ If you found this project interesting, consider giving it a star!

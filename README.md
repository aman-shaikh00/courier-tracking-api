# Courier Tracking API

A RESTful Courier Tracking API built using **Spring Boot, Spring Data JPA, Hibernate, and PostgreSQL**. The application allows users to book couriers, track shipments, update delivery status using a **State Machine**, generate unique tracking numbers, verify delivery through OTP, and maintain complete tracking history.

---

# Features

## Courier Booking

* Book New Courier
* Sender Details
* Receiver Details
* Package Information
* Auto Tracking Number Generation

## Package Tracking

* Track Package by Tracking Number
* Current Shipment Status
* Current Location
* Complete Tracking History

## Delivery Workflow

* Pickup
* In Transit
* Out for Delivery
* Delivered
* Cancelled

## OTP Delivery

* Automatic OTP Generation
* OTP Verification
* Secure Delivery Confirmation

## Tracking History

* Automatic Status History
* Timestamp for Every Status Change
* Shipment Timeline

---

# Tech Stack

## Backend

* Java 17
* Spring Boot 3
* Spring Data JPA
* Hibernate

## Database

* PostgreSQL

## Utilities

* Lombok
* Validation
* UUID (Tracking Number Generation)

## Build Tool

* Maven

---

# Project Structure

```text
src/main/java/com/courier
│
├── controller
│   └── CourierController.java
│
├── dto
│   ├── CourierRequest.java
│   └── OtpRequest.java
│
├── entity
│   ├── Courier.java
│   ├── TrackingHistory.java
│   └── CourierStatus.java
│
├── repository
│   ├── CourierRepository.java
│   └── TrackingHistoryRepository.java
│
├── service
│   └── CourierService.java
│
├── util
│   └── TrackingNumberGenerator.java
│
│
└── CourierTrackingApiApplication.java
```

---

# Database Design

## couriers

| Column           | Type             |
| ---------------- | ---------------- |
| id               | BIGINT           |
| tracking_number  | VARCHAR (Unique) |
| sender_name      | VARCHAR          |
| receiver_name    | VARCHAR          |
| source           | VARCHAR          |
| destination      | VARCHAR          |
| package_weight   | DOUBLE           |
| status           | VARCHAR          |
| current_location | VARCHAR          |
| delivery_otp     | INTEGER          |
| created_at       | TIMESTAMP        |

---

## tracking_history

| Column     | Type      |
| ---------- | --------- |
| id         | BIGINT    |
| courier_id | BIGINT    |
| status     | VARCHAR   |
| location   | VARCHAR   |
| updated_at | TIMESTAMP |

---

# Entity Relationship

```text
Courier
     │
     └──────── TrackingHistory
```

---

# Courier State Machine

```text
BOOKED
   │
   ▼
PICKED_UP
   │
   ▼
IN_TRANSIT
   │
   ▼
OUT_FOR_DELIVERY
   │
   ▼
DELIVERED
```

Invalid transitions are rejected automatically.

Example:

```text
BOOKED
   │
   ▼
DELIVERED ❌
```

---

# API Endpoints

## Courier APIs

### Book Courier

```http
POST /api/couriers
```

Request

```json
{
  "senderName":"Aman",
  "receiverName":"Rahul",
  "source":"Mumbai",
  "destination":"Pune",
  "packageWeight":2.5
}
```

---

### Track Courier

```http
GET /api/couriers/track/{trackingNumber}
```

Example

```http
GET /api/couriers/track/TRK-AB12CD34
```

---

## Status Update APIs

### Pickup

```http
PUT /api/couriers/{id}/pickup
```

---

### Transit

```http
PUT /api/couriers/{id}/transit
```

---

### Out For Delivery

```http
PUT /api/couriers/{id}/out-for-delivery
```

Generates a 4-digit OTP.

---

### Deliver

```http
PUT /api/couriers/{id}/deliver
```

Request

```json
{
  "otp":5812
}
```

---

## Tracking History

```http
GET /api/couriers/{id}/history
```

---

# Courier Workflow

```text
Book Courier
      │
Generate Tracking Number
      │
BOOKED
      │
Pickup
      │
PICKED_UP
      │
Transit
      │
IN_TRANSIT
      │
Out For Delivery
      │
Generate OTP
      │
Verify OTP
      │
DELIVERED
```

---

# Tracking Number Generation

Tracking numbers are generated automatically using UUID.

```java
"TRK-" + UUID.randomUUID()
        .toString()
        .substring(0,8)
        .toUpperCase();
```

Example

```text
TRK-AF83B921
```

---

# OTP Verification

During the **Out for Delivery** stage:

* A random 4-digit OTP is generated.
* The OTP is stored in the database.
* Delivery is completed only after successful OTP verification.

Example

```text
Generated OTP

5812
```

Deliver Request

```json
{
  "otp":5812
}
```

---

# State Machine Rules

| Current Status   | Allowed Next Status |
| ---------------- | ------------------- |
| BOOKED           | PICKED_UP           |
| PICKED_UP        | IN_TRANSIT          |
| IN_TRANSIT       | OUT_FOR_DELIVERY    |
| OUT_FOR_DELIVERY | DELIVERED           |

Any invalid transition throws an exception.

---

# PostgreSQL Configuration

## Create Database

```sql
CREATE DATABASE courier_tracking;
```

---

## application.properties

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/courier_tracking
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

---

# Running the Application

## Build

### Windows

```powershell
.\mvnw.cmd clean install
```

### Linux / macOS

```bash
./mvnw clean install
```

---

## Run

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

### Linux / macOS

```bash
./mvnw spring-boot:run
```

---

# Sample PostgreSQL Data

## Courier

```sql
INSERT INTO couriers(
tracking_number,
sender_name,
receiver_name,
source,
destination,
package_weight,
status,
current_location,
delivery_otp,
created_at
)
VALUES
(
'TRK-AB12CD34',
'Aman',
'Rahul',
'Mumbai',
'Pune',
2.5,
'OUT_FOR_DELIVERY',
'Mumbai',
5812,
NOW()
);
```

---

## Tracking History

```sql
INSERT INTO tracking_history(
courier_id,
status,
location,
updated_at
)
VALUES
(1,'BOOKED','Mumbai',NOW()),
(1,'PICKED_UP','Mumbai',NOW()),
(1,'IN_TRANSIT','Lonavala',NOW()),
(1,'OUT_FOR_DELIVERY','Pune',NOW());
```

---

# Verification Queries

```sql
SELECT * FROM couriers;

SELECT * FROM tracking_history;
```

---

# Suggested GitHub Screenshots

```text
01-book-courier.png
02-track-courier.png
03-pickup.png
04-transit.png
05-out-for-delivery.png
06-generated-otp.png
07-deliver.png
08-tracking-history.png
09-couriers-table.png
10-tracking-history-table.png
11-state-machine-validation.png
12-invalid-otp.png
```

---

# Skills Demonstrated

* Spring Boot REST APIs
* PostgreSQL
* Spring Data JPA
* Hibernate ORM
* DTO Pattern
* Repository Pattern
* Service Layer Architecture
* UUID Tracking Number Generation
* OTP Verification
* State Machine Implementation
* Transaction Management (`@Transactional`)
* Entity Relationships
* REST API Design
* Business Rule Validation
* Maven

---

# What I Learned

* State Machine Design
* Workflow-Based REST APIs
* Courier Tracking Systems
* Shipment Lifecycle Management
* OTP-Based Delivery Verification
* UUID Generation
* Tracking History Management
* Transaction Handling
* Enterprise Backend Architecture

---

# Future Enhancements

* JWT Authentication
* Email/SMS Notifications
* Live GPS Tracking
* Delivery Agent Management
* Estimated Delivery Time (ETA)
* Admin Dashboard
* Barcode/QR Code Tracking
* Redis Cache for Tracking
* Swagger/OpenAPI Documentation
* Docker & Kubernetes Deployment

---

# Author

**Aman**

**Java Backend Developer**

Spring Boot | PostgreSQL | Hibernate | REST APIs | State Machine | Courier Tracking | Logistics Backend

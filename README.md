# Notification-Service

Microservice developed with Spring Boot and Apache Kafka, responsible for consuming, processing, and managing asynchronous events related to hospital appointments.

The application follows the Event-Driven Architecture pattern, consuming Kafka messages to handle operations involving the creation, updating, cancellation, and completion of medical appointments.

The service also implements fault-tolerance strategies using the Retry Pattern and Dead Letter Topic (DLT), providing greater resilience and reliability in message processing.

## Purpose

This service consumes events sent through Apache Kafka and processes notifications related to:

- Appointment creation
- Appointment updates
- Appointment cancellations
- Appointment completion

---

## Technologies Used

- Java 17
- Spring Boot
- Spring Kafka
- Apache Kafka
- Maven
- Lombok
- SLF4J
- YAML Configuration

## Project Structure

```text
src/main/java
│
├── consumer
│   ├── AppointmentCreatedConsumer
│   ├── AppointmentUpdatedConsumer
│   ├── AppointmentCancelledConsumer
│   └── AppointmentFinalizedConsumer
│
├── event
│   ├── AppointmentCreatedEvent
│   ├── AppointmentUpdatedEvent
│   ├── AppointmentCancelledEvent
│   └── AppointmentFinalizedEvent
│
├── config
│   ├── KafkaConsumerConfig
│   └── KafkaErrorConfig
│
└── NotificationServiceApplication
```

## Configuration

The application settings are defined in the following file:

```text
src/main/resources/application.yaml
```

Example Kafka configuration:

```yaml
spring:
  kafka:
    bootstrap-servers: localhost:9092
```

## How to Run the Project

### Prerequisites

- Java 17+
- Maven
- Apache Kafka running locally

---

### Clone the Repository

```bash
git clone https://github.com/your-username/Notification-Service.git
```

---

### Run the Application

Linux/Mac:

```bash
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

## How It Works

The service listens to Kafka topics related to medical appointment events and automatically processes notifications.

### Consumed Events

- AppointmentCreatedEvent
- AppointmentUpdatedEvent
- AppointmentCancelledEvent
- AppointmentFinalizedEvent

## Tests

To run the tests:

```bash
./mvnw test
```

---

## Developer

Viviane Desousa# Notification-Service

Microservice developed with Spring Boot and Apache Kafka, responsible for consuming, processing, and managing asynchronous events related to hospital appointments.

The application follows the Event-Driven Architecture pattern, consuming Kafka messages to handle operations involving the creation, updating, cancellation, and completion of medical appointments.

The service also implements fault-tolerance strategies using the Retry Pattern and Dead Letter Topic (DLT), providing greater resilience and reliability in message processing.

## Purpose

This service consumes events sent through Apache Kafka and processes notifications related to:

- Appointment creation
- Appointment updates
- Appointment cancellations
- Appointment completion

---

## Technologies Used

- Java 17
- Spring Boot
- Spring Kafka
- Apache Kafka
- Maven
- Lombok
- SLF4J
- YAML Configuration

## Project Structure

```text
src/main/java
│
├── consumer
│   ├── AppointmentCreatedConsumer
│   ├── AppointmentUpdatedConsumer
│   ├── AppointmentCancelledConsumer
│   └── AppointmentFinalizedConsumer
│
├── event
│   ├── AppointmentCreatedEvent
│   ├── AppointmentUpdatedEvent
│   ├── AppointmentCancelledEvent
│   └── AppointmentFinalizedEvent
│
├── config
│   ├── KafkaConsumerConfig
│   └── KafkaErrorConfig
│
└── NotificationServiceApplication
```

## Configuration

The application settings are defined in the following file:

```text
src/main/resources/application.yaml
```

Example Kafka configuration:

```yaml
spring:
  kafka:
    bootstrap-servers: localhost:9092
```

## How to Run the Project

### Prerequisites

- Java 17+
- Maven
- Apache Kafka running locally

---

### Clone the Repository

```bash
git clone https://github.com/your-username/Notification-Service.git
```

---

### Run the Application

Linux/Mac:

```bash
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

## How It Works

The service listens to Kafka topics related to medical appointment events and automatically processes notifications.

### Consumed Events

- AppointmentCreatedEvent
- AppointmentUpdatedEvent
- AppointmentCancelledEvent
- AppointmentFinalizedEvent

## Tests

To run the tests:

```bash
./mvnw test
```

---

## Developer

Viviane Desousa

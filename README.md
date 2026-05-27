# Notification-Service

Microserviço desenvolvido com Spring Boot e Apache Kafka responsável pelo consumo, processamento e gerenciamento de eventos assíncronos relacionados a agendamentos hospitalares.

A aplicação segue o padrão de arquitetura orientada a eventos (Event-Driven Architecture), consumindo mensagens Kafka para tratar operações de criação, atualização, cancelamento e finalização de consultas médicas.

O serviço também implementa estratégias de tolerância a falhas utilizando Retry Pattern e Dead Letter Topic (DLT), garantindo maior resiliência e confiabilidade no processamento das mensagens.

##  Objetivo

Este serviço consome eventos enviados via Apache Kafka e processa notificações de:

- criação de consultas
- atualização de consultas
- cancelamento de consultas
- finalização de consultas

---

##  Tecnologias utilizadas

- Java 17
- Spring Boot
- Spring Kafka
- Apache Kafka
- Maven
- Lombok
- SLF4J
- YAML Configuration

## 📂 Estrutura do Projeto

    bash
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



##  Configuração

As configurações da aplicação estão no arquivo:

bash
src/main/resources/application.yaml


Exemplo de configuração Kafka:

  yaml
spring:
  kafka:
    bootstrap-servers: localhost:9092


##  Como executar o projeto

### Pré-requisitos

- Java 17+
- Maven
- Apache Kafka rodando localmente

---

### Clonar o repositório

```bash
git clone https://github.com/seu-usuario/Notification-Service.git
```

---

### Executar aplicação

Linux/Mac:

```bash
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```


## Funcionamento

O serviço escuta tópicos Kafka relacionados aos eventos de agendamento médico e processa notificações automaticamente.

### Eventos consumidos

- AppointmentCreatedEvent
- AppointmentUpdatedEvent
- AppointmentCancelledEvent
- AppointmentFinalizedEvent



##  Testes

Para executar os testes:

```bash
./mvnw test
```

---

## 👩‍💻 Desenvolvedora

Viviane Desousa

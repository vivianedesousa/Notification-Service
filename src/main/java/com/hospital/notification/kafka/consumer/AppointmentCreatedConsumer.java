package com.hospital.notification.kafka.consumer;
import com.hospital.notification.kafka.event.AppointmentCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.time.format.DateTimeFormatter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Service
public class AppointmentCreatedConsumer {
   private static final Logger log = LoggerFactory.getLogger(AppointmentCreatedConsumer.class);
   @KafkaListener(
          topics = "appointment-created-topic",
          groupId = "notification-service-group-v1",
          containerFactory = "appointmentCreatedKafkaListenerContainerFactory"
   )
   public void listen(AppointmentCreatedEvent createdEvent) {
    log.info("Kafka event received {}", createdEvent);
    String formattedDate = createdEvent
            .getScheduledAt()
            .format(
             DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

    log.info(
            "\nAppointment scheduled successfully.\n" +
            "Patient: {}\n" +
            "Doctor: {}\n" +
            "Specialty: {}\n" +
            "Date: {}\n" +
            "Description: {}",
            createdEvent.getPatientName(),
            createdEvent.getProfessionalName(),
            createdEvent.getProfessionalSpecialty(),
            formattedDate,
            createdEvent.getDescription()
    );
  }
}




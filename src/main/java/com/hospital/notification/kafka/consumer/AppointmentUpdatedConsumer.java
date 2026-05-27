
package com.hospital.notification.kafka.consumer;
import com.hospital.notification.kafka.event.AppointmentUpdatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import java.time.format.DateTimeFormatter;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Service
public class AppointmentUpdatedConsumer {
    private static final Logger log = LoggerFactory.getLogger(AppointmentUpdatedConsumer.class);
    @KafkaListener(
            topics = "appointment-updated-topic",
            groupId = "notification-service-group-v1",
            containerFactory = "appointmentUpdatedKafkaListenerContainerFactory"
    )
    public void listen(AppointmentUpdatedEvent updatedEvent) {
        String formattedDate =  updatedEvent
                .getScheduledAt()
                .format(  DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        log.info(
                "\nAppointment updated successfully.\n" +
                 "New date: {}\n" +
                 "Description: {}",
                 formattedDate,
                 updatedEvent.getDescription()
        );
    }
}


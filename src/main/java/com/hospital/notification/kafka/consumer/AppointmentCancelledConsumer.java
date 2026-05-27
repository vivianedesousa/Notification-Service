
package com.hospital.notification.kafka.consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.time.format.DateTimeFormatter;
import com.hospital.notification.kafka.event.AppointmentCancelledEvent;
@Service
public class AppointmentCancelledConsumer {
    private static final Logger log = LoggerFactory.getLogger(AppointmentCancelledConsumer.class);
    @KafkaListener(
           topics = "appointment-cancelled-topic",
           groupId = "notification-service-group-v1",
           containerFactory = "appointmentCancelledKafkaListenerContainerFactory"
    )

    public void listen(AppointmentCancelledEvent cancelledEvent) {
        String formattedDate = cancelledEvent
                .getScheduledAt()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

        log.info(
                "\nAppointment cancelled.\n" +
                "Scheduled date: {}\n" +
                "Description: {}",
                formattedDate,
                cancelledEvent.getDescription()
        );
    }
}
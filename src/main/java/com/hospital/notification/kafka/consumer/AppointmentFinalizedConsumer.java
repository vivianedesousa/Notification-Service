
package com.hospital.notification.kafka.consumer;
import com.hospital.notification.kafka.event.AppointmentFinalizedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
@Service
public class AppointmentFinalizedConsumer {
    private static final Logger log = LoggerFactory.getLogger(AppointmentFinalizedConsumer.class);
    @KafkaListener(
           topics = "appointment-finalized-topic",
           groupId = "notification-service-group-v1",
           containerFactory = "appointmentFinalizedKafkaListenerContainerFactory"
    )

    public void listen(AppointmentFinalizedEvent finalizedEvent) {
        log.info(
                "\nAppointment finalized successfully.\n" +
                "Description: {}\n" +
                "Thank you for visiting us!",
                finalizedEvent.getDescription()
        );
    }
}
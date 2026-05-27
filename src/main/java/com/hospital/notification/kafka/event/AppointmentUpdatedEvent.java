package com.hospital.notification.kafka.event;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentUpdatedEvent {

    private Long id;
    private String description;
    private LocalDateTime scheduledAt;
}

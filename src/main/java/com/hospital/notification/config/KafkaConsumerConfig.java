package com.hospital.notification.config;
import com.hospital.notification.kafka.event.AppointmentCancelledEvent;
import com.hospital.notification.kafka.event.AppointmentCreatedEvent;
import com.hospital.notification.kafka.event.AppointmentFinalizedEvent;
import com.hospital.notification.kafka.event.AppointmentUpdatedEvent;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import java.util.HashMap;
import java.util.Map;
@Configuration
public class KafkaConsumerConfig {
    @Bean
    public ConsumerFactory<String, AppointmentCreatedEvent>
    appointmentCreatedConsumerFactory() {
        JsonDeserializer<AppointmentCreatedEvent> deserializer =
                new JsonDeserializer<>(AppointmentCreatedEvent.class);
        deserializer.addTrustedPackages(
                "com.hospital.notification.kafka.event"
        );
        deserializer.setUseTypeHeaders(false);
        return new DefaultKafkaConsumerFactory<>(
                consumerConfigs(),
                new StringDeserializer(),
                deserializer
        );
    }


    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, AppointmentCreatedEvent>
    appointmentCreatedKafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, AppointmentCreatedEvent>
                factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(
                appointmentCreatedConsumerFactory()
        );
        return factory;
    }


    @Bean
    public ConsumerFactory<String, AppointmentUpdatedEvent>
    appointmentUpdatedConsumerFactory() {
        JsonDeserializer<AppointmentUpdatedEvent> deserializer =
                new JsonDeserializer<>(AppointmentUpdatedEvent.class);
        deserializer.addTrustedPackages(
                "com.hospital.notification.kafka.event"
        );
        deserializer.setUseTypeHeaders(false);
        return new DefaultKafkaConsumerFactory<>(
                consumerConfigs(),
                new StringDeserializer(),
                deserializer
        );
    }


    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, AppointmentUpdatedEvent>
    appointmentUpdatedKafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, AppointmentUpdatedEvent>
                factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(
                appointmentUpdatedConsumerFactory()
        );
        return factory;
    }


    @Bean
    public ConsumerFactory<String, AppointmentFinalizedEvent>
    appointmentFinalizedEventConsumerFactory() {
        JsonDeserializer<AppointmentFinalizedEvent> deserializer =
                new JsonDeserializer<>(AppointmentFinalizedEvent.class);
        deserializer.addTrustedPackages(
                "com.hospital.notification.kafka.event"
        );
        deserializer.setUseTypeHeaders(false);
        return new DefaultKafkaConsumerFactory<>(
                consumerConfigs(),
                new StringDeserializer(),
                deserializer
        );
    }


    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, AppointmentFinalizedEvent>
    appointmentFinalizedKafkaListenerContainerFactory() {

        ConcurrentKafkaListenerContainerFactory<String, AppointmentFinalizedEvent>
                factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(
                appointmentFinalizedEventConsumerFactory()
        );
        return factory;
    }


   // cancell
    @Bean
    public ConsumerFactory<String, AppointmentCancelledEvent>
   appointmentCancelledEventConsumerFactory() {
        JsonDeserializer<AppointmentCancelledEvent> deserializer =
                new JsonDeserializer<>(AppointmentCancelledEvent.class);
        deserializer.addTrustedPackages(
                "com.hospital.notification.kafka.event"
        );
        deserializer.setUseTypeHeaders(false);
        return new DefaultKafkaConsumerFactory<>(
                consumerConfigs(),
                new StringDeserializer(),
                deserializer
        );
    }
      @Bean
        public ConcurrentKafkaListenerContainerFactory<String, AppointmentCancelledEvent>
        appointmentCancelledKafkaListenerContainerFactory() {
            ConcurrentKafkaListenerContainerFactory<String, AppointmentCancelledEvent>
                    factory =
                    new ConcurrentKafkaListenerContainerFactory<>();
            factory.setConsumerFactory(
                    appointmentCancelledEventConsumerFactory()
            );
            return factory;
        }

        private Map<String, Object> consumerConfigs () {
            Map<String, Object> props = new HashMap<>();
            props.put(
                    "bootstrap.servers",
                    "localhost:9092"
            );
            props.put(
                    "group.id",
                    "notification-service-group-v6"
            );
            props.put(
                    "auto.offset.reset",
                    "earliest"
            );
            return props;
        }
    }

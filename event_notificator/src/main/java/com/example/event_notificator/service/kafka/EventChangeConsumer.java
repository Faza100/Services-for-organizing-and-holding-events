package com.example.event_notificator.service.kafka;

import java.time.format.DateTimeFormatter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.event_notificator.dto.kafka.EventChangeMessage;
import com.example.event_notificator.mapper.NotificationMapper;
import com.example.event_notificator.model.Notification;
import com.example.event_notificator.repository.NotificationRepository;

@Service
public class EventChangeConsumer {

    private static final Logger log = LoggerFactory.getLogger(EventChangeConsumer.class);

    private final NotificationRepository notificationRepository;

    private final NotificationMapper notificationMapper;

    public EventChangeConsumer(NotificationRepository notificationRepository,
            NotificationMapper notificationMapper) {
        this.notificationRepository = notificationRepository;
        this.notificationMapper = notificationMapper;
    }

    @KafkaListener(topics = "event-changes", groupId = "event-service-group")
    public void consume(EventChangeMessage message) {
        log.info("Received event change message for eventId: {}", message.getEventId());
        notificationRepository.save(notificationMapper.toEntity(processEventChange(message)));
        log.info("Successfully processed event change for eventId: {}", message.getEventId());
    }

    private Notification processEventChange(EventChangeMessage message) {
        log.debug("Processing changes for event: {}", message.getEventId());
        Notification newMessage = new Notification(
                message.getOwnerId(),
                message.getEventId(),
                message.getUsers(),
                message.getChangedById(),
                createMessage(message));
        return newMessage;
    }

    public String createMessage(EventChangeMessage message) {
        StringBuilder sb = new StringBuilder();

        if (message.getName() != null && message.getName().getOldField() != null) {
            sb.append(String.format("Name changed from '%s' to '%s'. ",
                    message.getName().getOldField(),
                    message.getName().getNewField()));
        }

        if (message.getMaxPlaces() != null && message.getMaxPlaces().getOldField() != null) {
            sb.append(String.format("Maximum number of seats changed from %d to %d. ",
                    message.getMaxPlaces().getOldField(),
                    message.getMaxPlaces().getNewField()));
        }

        if (message.getDate() != null && message.getDate().getOldField() != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
            sb.append(String.format("Date changed from '%s' to '%s'. ",
                    message.getDate().getOldField().format(formatter),
                    message.getDate().getNewField().format(formatter)));
        }

        if (message.getCost() != null && message.getCost().getOldField() != null) {
            sb.append(String.format("Price changed from %d to %d. ",
                    message.getCost().getOldField(),
                    message.getCost().getNewField()));
        }

        if (message.getDuration() != null && message.getDuration().getOldField() != null) {
            sb.append(String.format("Duration changed from %d min to %d min. ",
                    message.getDuration().getOldField(),
                    message.getDuration().getNewField()));
        }

        if (message.getLocationId() != null && message.getLocationId().getOldField() != null) {
            sb.append(String.format("Location changed from ID %d to ID %d. ",
                    message.getLocationId().getOldField(),
                    message.getLocationId().getNewField()));
        }

        if (message.getStatus() != null && message.getStatus().getOldField() != null) {
            sb.append(String.format("Status changed from '%s' to '%s'. ",
                    message.getStatus().getOldField(),
                    message.getStatus().getNewField()));
        }

        if (sb.length() == 0) {
            return "No changes were found.";
        }

        return sb.toString();
    }
}

package com.example.event_notificator.mapper;

import org.springframework.stereotype.Component;

import com.example.event_notificator.dto.NotificationResponse;
import com.example.event_notificator.entity.NotificationEntity;
import com.example.event_notificator.model.Notification;

@Component
public class NotificationMapper {

    public NotificationEntity toEntity(Notification model) {
        return new NotificationEntity(
                model.getOwnerId(),
                model.getEventId(),
                model.getUsers(),
                model.getChangedByUserId(),
                model.getMessage(),
                model.getIsRead(),
                model.getCreatedAt());
    }

    public Notification toModel(NotificationEntity entity) {
        return new Notification(
                entity.getId(),
                entity.getOwnerId(),
                entity.getEventId(),
                entity.getUsers(),
                entity.getChangedByUserId(),
                entity.getMessage(),
                entity.getIsRead(),
                entity.getCreatedAt());
    }

    public NotificationResponse toDto(Notification model) {
        return new NotificationResponse(
                model.getId(),
                model.getOwnerId(),
                model.getEventId(),
                model.getUsers(),
                model.getChangedByUserId(),
                model.getMessage(),
                model.getIsRead(),
                model.getCreatedAt());
    }

}

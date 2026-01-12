package com.example.event_notificator.model;

import java.time.LocalDateTime;
import java.util.List;

public class Notification {

    private Long id;

    private Long eventId;

    private List<Long> users;

    private Long ownerId;

    private Long changedByUserId;

    private String message;

    private LocalDateTime createdAt;

    private Boolean isRead;

    public Notification(
            Long ownerId,
            Long eventId,
            List<Long> users,
            Long changedByUserId,
            String message) {
        this.eventId = eventId;
        this.ownerId = ownerId;
        this.users = users;
        this.changedByUserId = changedByUserId;
        this.message = message;
        this.isRead = false;
        this.createdAt = LocalDateTime.now();
    }

    public Notification(
            Long id,
            Long ownerId,
            Long eventId,
            List<Long> users,
            Long changedByUserId,
            String message,
            Boolean isRead,
            LocalDateTime createdAt) {
        this.id = id;
        this.eventId = eventId;
        this.ownerId = ownerId;
        this.users = users;
        this.changedByUserId = changedByUserId;
        this.message = message;
        this.isRead = isRead;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public List<Long> getUsers() {
        return users;
    }

    public void setUser(List<Long> users) {
        this.users = users;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Boolean getIsRead() {
        return isRead;
    }

    public void setIsRead(Boolean isRead) {
        this.isRead = isRead;
    }

    public Long getChangedByUserId() {
        return changedByUserId;
    }

    public void setChangedByUserId(Long changedByUserId) {
        this.changedByUserId = changedByUserId;
    }

}

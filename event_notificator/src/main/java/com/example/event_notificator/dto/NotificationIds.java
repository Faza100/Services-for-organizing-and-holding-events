package com.example.event_notificator.dto;

import java.util.List;

public class NotificationIds {

    private List<Long> notificationIds;

    public NotificationIds() {
    }

    public NotificationIds(List<Long> notificationIds) {
        this.notificationIds = notificationIds;
    }

    public List<Long> getNotificationIds() {
        return notificationIds;
    }

    public void setNotificationIds(List<Long> notificationIds) {
        this.notificationIds = notificationIds;
    }

}

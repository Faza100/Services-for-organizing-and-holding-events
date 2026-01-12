package com.example.event_notificator.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.event_notificator.dto.NotificationIds;
import com.example.event_notificator.dto.NotificationResponse;
import com.example.event_notificator.mapper.NotificationMapper;
import com.example.event_notificator.model.Notification;
import com.example.event_notificator.service.NotificationService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/notifications")
@SecurityRequirement(name = "JWT")
public class NotificationController {

    private static final Logger log = LoggerFactory.getLogger(NotificationController.class);

    private final NotificationService notificationService;

    private final NotificationMapper notificationMapper;

    public NotificationController(
            NotificationService notificationService,
            NotificationMapper notificationMapper) {
        this.notificationService = notificationService;
        this.notificationMapper = notificationMapper;
    }

    @GetMapping
    public ResponseEntity<List<NotificationResponse>> getUnreadNotifications() {
        log.info("Request to get all unread notifications of the user");
        List<Notification> notifications = notificationService.getUnreadNotifications();
        List<NotificationResponse> notificationsDtos = notifications.stream()
                .map(notificationMapper::toDto)
                .toList();
        log.info("Getting all unread notifications of the user, in quantity: {}",
                notificationsDtos.size());
        return ResponseEntity.ok(notificationsDtos);
    }

    @PostMapping
    public ResponseEntity<List<NotificationResponse>> readingNotifications(
            @RequestBody NotificationIds notificationIds) {
        log.info("Request to Mark transmitted notifications as read");
        notificationService.markAsRead(notificationIds.getNotificationIds());
        return ResponseEntity.status(204).build();
    }
}

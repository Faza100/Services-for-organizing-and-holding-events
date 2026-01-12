package com.example.event_notificator.service;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.event_notificator.dto.NotificationIds;
import com.example.event_notificator.entity.NotificationEntity;
import com.example.event_notificator.mapper.NotificationMapper;
import com.example.event_notificator.model.Notification;
import com.example.event_notificator.repository.NotificationRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    private final NotificationRepository notificationRepository;

    private final NotificationMapper notificationMapper;

    public NotificationService(NotificationRepository notificationRepository,
            NotificationMapper notificationMapper) {
        this.notificationRepository = notificationRepository;
        this.notificationMapper = notificationMapper;
    }

    @Transactional(readOnly = true)
    public List<Notification> getUnreadNotifications() {
        log.info("Getting unread notifications");
        Long userId = getCurrentUserId();
        log.info("Current user ID: {}", userId);

        List<Notification> notifications = getUsersUnreadNotifications(userId);
        log.info("Found {} unread notifications for user {}", notifications.size(), userId);
        return notifications;
    }

    @Transactional
    public void markAsRead(List<Long> notificationIds) {

        if (notificationIds == null || notificationIds.isEmpty()) {
            log.info("No notification IDs provided");
            return;
        }

        Long userId = getCurrentUserId();
        log.info("Current user ID: {}", userId);

        List<Notification> userNotifications = getUsersUnreadNotifications(userId);
        log.debug("User has {} unread notifications", userNotifications.size());

        List<Notification> notificationsToUpdate = userNotifications.stream()
                .filter(notification -> notificationIds.contains(notification.getId()))
                .toList();
        log.debug("Found {} notifications to mark as read", notificationsToUpdate.size());

        for (Notification notification : notificationsToUpdate) {
            notification.setIsRead(true);
        }

        List<NotificationEntity> notificationsEntitys = notificationsToUpdate.stream()
                .map(notificationMapper::toEntity)
                .toList();

        notificationRepository.saveAll(notificationsEntitys);
        log.info("Successfully marked {} notifications as read for user {}",
                notificationsToUpdate.size(), userId);
    }

    private List<Notification> getUsersUnreadNotifications(Long userId) {
        return notificationRepository.findByOwnerIdAndIsReadFalse(userId)
                .stream()
                .map(notification -> notificationMapper.toModel(notification))
                .filter(notification -> !notification.getIsRead())
                .toList();
    }

    private Long getCurrentUserId() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        log.debug("Authentication object: {}", authentication);

        Object details = authentication.getDetails();
        log.debug("Authentication details: {}", details);

        if (details == null) {
            log.error("Authentication details are null. Check JwtTokenFilterService configuration");
            throw new IllegalStateException("Authentication details are null");
        }

        if (!(details instanceof Map)) {
            log.error("Authentication details is not a Map. Actual type: {}",
                    details.getClass().getName());
            throw new IllegalStateException("Authentication details is not a Map");
        }

        @SuppressWarnings("unchecked")
        Map<String, Object> detailsMap = (Map<String, Object>) details;

        Object userIdObj = detailsMap.get("userId");
        log.debug("User ID object from details: {}", userIdObj);

        try {
            Long userId = convertToLong(userIdObj);
            log.debug("Successfully extracted user ID: {}", userId);
            return userId;
        } catch (Exception e) {
            log.error("Failed to convert user ID to Long. Value: {}, Type: {}",
                    userIdObj, userIdObj.getClass().getName(), e);
            throw new IllegalStateException("Invalid user ID format: " + userIdObj);
        }
    }

    private Long convertToLong(Object value) {
        if (value instanceof Long) {
            return (Long) value;
        } else {
            throw new IllegalArgumentException(
                    "Cannot convert type " + value.getClass().getName() + " to Long");
        }
    }
}

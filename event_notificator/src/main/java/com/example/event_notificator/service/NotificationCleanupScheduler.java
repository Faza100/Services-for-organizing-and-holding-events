package com.example.event_notificator.service;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.example.event_notificator.repository.NotificationRepository;

import jakarta.annotation.PostConstruct;

@Component
@ConditionalOnProperty(name = "notification.cleanup.enabled", havingValue = "true", matchIfMissing = true)
public class NotificationCleanupScheduler {

    private static final Logger log = LoggerFactory.getLogger(NotificationCleanupScheduler.class);

    private final NotificationRepository notificationRepository;

    @Value("${notification.cleanup.days-to-keep}")
    private int daysToKeep;

    @Value("${notification.cleanup.cron}")
    private String cron;

    public NotificationCleanupScheduler(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @PostConstruct
    public void init() {
        log.info("NotificationCleanupScheduler инициализирован!");
        log.info("daysToKeep: {}", daysToKeep);
        log.info("cron: {}", cron);
        log.info("Шедулер активен и будет работать по расписанию");
    }

    @Scheduled(cron = "${notification.cleanup.cron}")
    @Transactional
    public void cleanupOldNotifications() {
        log.info("Starting scheduled cleanup of notifications older than {} days", daysToKeep);

        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(daysToKeep);
        log.debug("Cutoff date: {}", cutoffDate);

        try {
            long startTime = System.currentTimeMillis();

            int deletedCount = notificationRepository.deleteAllOlderThan(cutoffDate);

            long duration = System.currentTimeMillis() - startTime;

            if (deletedCount > 0) {
                log.info("Deleted {} notifications older than {} days. Duration: {} ms",
                        deletedCount, daysToKeep, duration);
            } else {
                log.debug("No notifications to delete (older than {} days)", daysToKeep);
            }

        } catch (Exception e) {
            log.error("Failed to delete old notifications", e);
        }
    }
}
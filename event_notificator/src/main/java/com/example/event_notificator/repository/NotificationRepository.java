package com.example.event_notificator.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.event_notificator.entity.NotificationEntity;
import com.example.event_notificator.model.Notification;

@Repository
public interface NotificationRepository extends JpaRepository<NotificationEntity, Long> {

    List<NotificationEntity> findByOwnerIdAndIsReadFalse(Long ownerId);

    @Modifying
    @Query("DELETE FROM NotificationEntity n WHERE n.createdAt < :cutoffDate")
    int deleteAllOlderThan(@Param("cutoffDate") LocalDateTime cutoffDate);

    List<Notification> findTop5ByOrderByCreatedAtDesc();
}
package com.purohitdarpan.notification.repository;

import com.purohitdarpan.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification,Long> {
    List<Notification> findByReadStatusFalse();


    boolean existsByMessageAndCreatedAtBetween(
            String message,
            LocalDateTime start,
            LocalDateTime end
    );
}

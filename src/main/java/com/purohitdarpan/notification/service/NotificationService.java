package com.purohitdarpan.notification.service;

import com.purohitdarpan.calendar.entity.CalendarEvent;
import com.purohitdarpan.calendar.repository.CalendarRepository;
import com.purohitdarpan.notification.entity.Notification;
import com.purohitdarpan.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final CalendarRepository calendarRepository;
    private final NotificationRepository notificationRepository;

    //  Runs every day at 6 AM
    @Scheduled(cron = "0 0 6 * * ?")
    public void generateDailyNotifications() {

        LocalDate today = LocalDate.now();
        LocalDate tomorrow = today.plusDays(1);

        // Today events
        List<CalendarEvent> todayEvents =
                calendarRepository.findByEventDate(today);

        for (CalendarEvent event : todayEvents) {

            String message = "Today is " + event.getTitle();

            Notification notification = Notification.builder()
                    .title("Festival Alert")
                    .message(message)
                    .createdAt(LocalDateTime.now())
                    .readStatus(false)
                    .build();

            LocalDateTime startOfDay = today.atStartOfDay();
            LocalDateTime endOfDay = today.atTime(23, 59);

            boolean exists = notificationRepository
                    .existsByMessageAndCreatedAtBetween(
                            message,
                            startOfDay,
                            endOfDay
                    );

            if (!exists) {
                notificationRepository.save(notification);
            }
        }

        // Tomorrow reminder
        List<CalendarEvent> tomorrowEvents =
                calendarRepository.findByEventDate(tomorrow);

        for (CalendarEvent event : tomorrowEvents) {

            String message = "Tomorrow is " + event.getTitle();

            Notification reminder = Notification.builder()
                    .title("Reminder")
                    .message(message)
                    .createdAt(LocalDateTime.now())
                    .readStatus(false)
                    .build();

            LocalDateTime startOfDay = today.atStartOfDay();
            LocalDateTime endOfDay = today.atTime(23, 59);

            boolean exists = notificationRepository
                    .existsByMessageAndCreatedAtBetween(
                            message,
                            startOfDay,
                            endOfDay
                    );

            if (!exists) {
                notificationRepository.save(reminder);
            }
        }
    }

    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    public List<Notification> getUnreadNotifications() {
        return notificationRepository.findByReadStatusFalse();
    }

    public void markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        notification.setReadStatus(true);
        notificationRepository.save(notification);
    }
}

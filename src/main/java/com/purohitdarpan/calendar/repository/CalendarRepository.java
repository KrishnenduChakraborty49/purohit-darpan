package com.purohitdarpan.calendar.repository;

import com.purohitdarpan.calendar.entity.CalendarEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CalendarRepository extends JpaRepository<CalendarEvent,Long> {
    List<CalendarEvent> findByEventDate(LocalDate eventDate);
}

package com.purohitdarpan.calendar.controller;

import com.purohitdarpan.calendar.dto.CalendarFullResponse;
import com.purohitdarpan.calendar.dto.CalendarRequest;
import com.purohitdarpan.calendar.entity.CalendarEvent;
import com.purohitdarpan.calendar.service.CalendarService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/calendar")
@RequiredArgsConstructor
public class CalendarController {

    private final CalendarService calendarService;

    // ADMIN → Create event
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<CalendarEvent> createEvent(
            @RequestBody CalendarRequest request) {

        return ResponseEntity.ok(
                calendarService.createEvent(request)
        );
    }

    // USER + ADMIN → View all events
    @GetMapping
    public ResponseEntity<List<CalendarEvent>> getAllEvents() {

        return ResponseEntity.ok(
                calendarService.getAllEvents()
        );
    }

    // USER + ADMIN → View by date
    @GetMapping("/date")
    public ResponseEntity<List<CalendarEvent>> getByDate(
            @RequestParam LocalDate date) {

        return ResponseEntity.ok(
                calendarService.getEventsByDate(date)
        );
    }
    @GetMapping("/full")
    public ResponseEntity<CalendarFullResponse> getFullCalendar(
            @RequestParam LocalDate date) {

        return ResponseEntity.ok(
                calendarService.getFullCalendar(date)
        );
    }
}

package com.purohitdarpan.calendar.service;

import com.purohitdarpan.calendar.dto.CalendarFullResponse;
import com.purohitdarpan.calendar.dto.CalendarRequest;
import com.purohitdarpan.calendar.entity.CalendarEvent;

import java.time.LocalDate;
import java.util.List;

public interface CalendarService {
    CalendarEvent createEvent(CalendarRequest request);

    List<CalendarEvent> getAllEvents();

    List<CalendarEvent> getEventsByDate(LocalDate date);

    CalendarFullResponse getFullCalendar(LocalDate date);

}

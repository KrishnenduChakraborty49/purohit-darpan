package com.purohitdarpan.calendar.service.implementation;

import com.purohitdarpan.calendar.dto.CalendarFullResponse;
import com.purohitdarpan.calendar.dto.CalendarRequest;
import com.purohitdarpan.calendar.dto.PanchangResponse;
import com.purohitdarpan.calendar.entity.CalendarEvent;
import com.purohitdarpan.calendar.repository.CalendarRepository;
import com.purohitdarpan.calendar.service.CalendarService;
import com.purohitdarpan.calendar.service.PanchangApiService;
import com.purohitdarpan.calendar.service.PanchangService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CalendarServiceImplementation implements CalendarService {
    private final CalendarRepository calendarRepository;
    private final PanchangService panchangService;
    @Override
    public CalendarEvent createEvent(CalendarRequest request) {

        CalendarEvent event = CalendarEvent.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .eventDate(request.getEventDate())
                .category(request.getCategory())
                .build();

        return calendarRepository.save(event);
    }

    @Override
    public List<CalendarEvent> getAllEvents() {
        return calendarRepository.findAll();
    }

    @Override
    public List<CalendarEvent> getEventsByDate(LocalDate date) {
        return calendarRepository.findByEventDate(date);
    }

    @Override
    public CalendarFullResponse getFullCalendar(LocalDate date) {

        List<CalendarEvent> events =
                calendarRepository.findByEventDate(date);

        List<String> festivalNames = events.stream()
                .map(CalendarEvent::getTitle)
                .toList();

        PanchangResponse panchang =
                panchangService.getPanchang(date);

        return CalendarFullResponse.builder()
                .date(date)
                .tithi(panchang.getTithi())
                .nakshatra(panchang.getNakshatra())
                .sunrise(panchang.getSunrise())
                .sunset(panchang.getSunset())
                .festivals(festivalNames)
                .build();
    }
}

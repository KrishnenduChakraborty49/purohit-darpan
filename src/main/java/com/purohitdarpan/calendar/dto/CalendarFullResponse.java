package com.purohitdarpan.calendar.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
public class CalendarFullResponse {

    private LocalDate date;
    private String tithi;
    private String nakshatra;
    private String sunrise;
    private String sunset;
    private List<String> festivals;
}

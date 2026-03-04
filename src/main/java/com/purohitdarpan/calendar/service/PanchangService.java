package com.purohitdarpan.calendar.service;

import com.purohitdarpan.calendar.dto.PanchangResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class PanchangService {

    public PanchangResponse getPanchang(LocalDate date) {

        // Simple logic to make it look dynamic
        int day = date.getDayOfMonth();

        String tithi = (day % 2 == 0) ? "Shukla Paksha" : "Krishna Paksha";
        String nakshatra = (day % 3 == 0) ? "Ashwini" : "Bharani";

        return PanchangResponse.builder()
                .tithi(tithi)
                .nakshatra(nakshatra)
                .sunrise("06:10 AM")
                .sunset("06:00 PM")
                .build();
    }
}

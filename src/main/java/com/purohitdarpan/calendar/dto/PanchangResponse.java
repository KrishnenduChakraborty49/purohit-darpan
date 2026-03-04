package com.purohitdarpan.calendar.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PanchangResponse {

    private String tithi;
    private String nakshatra;
    private String sunrise;
    private String sunset;
}

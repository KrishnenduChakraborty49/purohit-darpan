package com.purohitdarpan.calendar.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PanchangApiService {

    private final WebClient rapidApiWebClient;

    @Value("${rapidapi.key}")
    private String apiKey;

    @Value("${rapidapi.host}")
    private String apiHost;

    public String getPanchang(LocalDate date) {

        return rapidApiWebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/hindu-calendar")  // replace with actual endpoint
                        .queryParam("date", date)
                        .build())
                .header("X-RapidAPI-Key", apiKey)
                .header("X-RapidAPI-Host", apiHost)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}

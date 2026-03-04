package com.purohitdarpan.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    @Bean
    public WebClient rapidApiWebClient() {
        return WebClient.builder()
                .baseUrl("https://example.p.rapidapi.com") // replace with real host
                .build();
    }
}

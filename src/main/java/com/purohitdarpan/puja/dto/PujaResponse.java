package com.purohitdarpan.puja.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PujaResponse {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String category;
    private List<String> videoUrls;
}

package com.purohitdarpan.puja.dto;

import lombok.*;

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
}

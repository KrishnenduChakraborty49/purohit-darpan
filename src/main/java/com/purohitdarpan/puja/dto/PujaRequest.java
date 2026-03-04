package com.purohitdarpan.puja.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PujaRequest {
    private String name;
    private String description;
    private Double price;
    private String category;
}

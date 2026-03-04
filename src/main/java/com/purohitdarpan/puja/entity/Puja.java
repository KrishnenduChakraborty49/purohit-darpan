package com.purohitdarpan.puja.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="pujas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Puja {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    private Double price;

    private String category;

    private LocalDateTime createdAt;

    @Column(name = "ebook_path")
    private String ebookPath;
}

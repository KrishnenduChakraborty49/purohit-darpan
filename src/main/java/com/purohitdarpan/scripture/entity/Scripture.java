package com.purohitdarpan.scripture.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "scriptures")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Scripture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private Integer chapter;

    private Integer verseNumber;

    @Column(length = 5000)
    private String originalText;

    @Column(length = 5000)
    private String translation;

    @Column(length = 5000)
    private String explanation;

    private String category;

    private LocalDateTime createdAt;
}

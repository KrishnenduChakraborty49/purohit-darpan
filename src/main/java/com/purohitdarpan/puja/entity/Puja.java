package com.purohitdarpan.puja.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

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

    @ElementCollection
    @CollectionTable(name = "puja_videos", joinColumns = @JoinColumn(name = "puja_id"))
    @Column(name = "video_url")
    private List<String> videoUrls;
}

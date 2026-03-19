package com.purohitdarpan.scripture.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "scriptures")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Scripture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title; // e.g., "Mahabharat" or "Adi Parva"

    private String author;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "content_path")
    private String contentPath;

    // New: Link to the main book
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Scripture parentScripture;

    // New: List of all Parvas/Chapters for this book
    @OneToMany(mappedBy = "parentScripture", cascade = CascadeType.ALL)
    private List<Scripture> subSections;
}
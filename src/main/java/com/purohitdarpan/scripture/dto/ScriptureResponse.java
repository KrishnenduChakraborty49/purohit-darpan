package com.purohitdarpan.scripture.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ScriptureResponse {
    private Long id;
    private String title;
    private String author;
    private String description;
    private String contentPath;    // The path to the PDF file
    private Long parentId;         // The ID of the parent scripture

}

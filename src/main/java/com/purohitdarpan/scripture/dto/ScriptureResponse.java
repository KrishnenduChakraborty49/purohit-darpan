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
    private Integer chapter;
    private Integer verseNumber;
    private String originalText;
    private String translation;
    private String explanation;
    private String category;

}

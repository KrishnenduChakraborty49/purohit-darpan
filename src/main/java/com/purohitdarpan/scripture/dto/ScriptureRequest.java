package com.purohitdarpan.scripture.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ScriptureRequest {
    private String title;
    private Integer chapter;
    private Integer verseNumber;
    private String originalText;
    private String translation;
    private String explanation;
    private String category;
}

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
    private String title;          // e.g., "Adi Parva"
    private String author;         // e.g., "Ved Vyas"
    private String description;    // Brief about this specific part
    private Long parentId;
}

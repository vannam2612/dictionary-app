package com.example.dictionary.app.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WordResponse {
    private Long id;
    private String english;
    private String vietnamese;
}

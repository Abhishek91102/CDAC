package com.codearena.backend.dto;

import lombok.Data;

import java.util.List;

@Data
public class McqQuestionJsonDTO {
    private String title;
    private String description;
    private String difficulty;
    private int points;
    private int timeLimit;
    private List<McqOptionJsonDTO> options;
}


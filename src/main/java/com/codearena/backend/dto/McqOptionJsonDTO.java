package com.codearena.backend.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class McqOptionJsonDTO {
    private String optionText;
    @JsonProperty("isCorrect")
    private boolean correct;
}
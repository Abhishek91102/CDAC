package com.codearena.backend.entity;

import com.codearena.backend.config.Auditable;
import com.codearena.backend.utils.constant.Difficulty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Where;

import java.io.Serializable;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Where(clause = "is_deleted = 0")
@Data
public class MCQQuestion extends Auditable<String> implements Serializable {

    private String title;
    private String description;
    @Enumerated(EnumType.STRING)
    private Difficulty difficulty;

    private int points;

    // ✅ Time limit to answer (in seconds)
    private int timeLimit;

}


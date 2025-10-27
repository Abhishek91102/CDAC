package com.codearena.backend.entity;

import com.codearena.backend.config.Auditable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
public class McqQuestionTags extends Auditable<String> implements Serializable {

    private String optionText;

    private boolean isCorrect;

    @ManyToOne
    private MCQQuestion mcqQuestion;
}

package com.codearena.backend.entity;

import com.codearena.backend.config.Auditable;
import jakarta.persistence.Entity;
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
public class Mcq extends Auditable<String> implements Serializable {
    @ManyToOne
    private Question question;

    @ManyToOne
    private DropList correctAnswer;
    @ManyToOne
    private DropList optionA;
    @ManyToOne
    private DropList optionB;
    @ManyToOne
    private DropList optionC;
    @ManyToOne
    private DropList optionD;
}

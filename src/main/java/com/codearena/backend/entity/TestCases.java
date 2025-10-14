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
public class TestCases extends Auditable<String> implements Serializable {
    @ManyToOne
    private Question question;
    private String input;
    private String expectedOutput;
    private boolean isSample;
    private int marks;
}

package com.codearena.backend.entity;


import com.codearena.backend.config.Auditable;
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
public class TestResult extends Auditable<String> implements Serializable {

    @ManyToOne
    private Submission submission;

    @ManyToOne
    private TestCase testCase;

    private String inputUsed;

    private String expectedOutput;

    private String actualOutput;

    private boolean passed;

    private double executionTime; // ms or sec
    private double memoryUsed; // MB

    private String errorMessage; // e.g. runtime or compilation errors
}

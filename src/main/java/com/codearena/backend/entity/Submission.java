package com.codearena.backend.entity;


import com.codearena.backend.config.Auditable;
import com.codearena.backend.utils.constant.SubmissionStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Where;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Where(clause = "is_deleted = 0")
@Data
public class Submission extends Auditable<String> implements Serializable {

    @ManyToOne
    private User user;

    @ManyToOne
    private CodingQuestion question;

    private String language; // e.g. "python", "java", "cpp"

    private String sourceCode;

    private LocalDateTime submittedAt = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    private SubmissionStatus status; // e.g. PENDING, ACCEPTED, WRONG_ANSWER, RUNTIME_ERROR

    private int score; // e.g. 100, 80, 0 etc.

    private double executionTime; // in seconds
    private double memoryUsed; // in MB

    private String compilerMessage; // from Piston API if error occurs

}

package com.codearena.backend.entity;

import com.codearena.backend.config.Auditable;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Where;

import java.io.Serializable;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Where(clause = "is_deleted = 0")
public class CodingLanguage extends Auditable<String> implements Serializable {

    private String name;       // e.g., "Python 3", "Java 17"
    private String version;    // e.g., "3.10.0", "17.0.2"
    private String slug;       // e.g., "python", "java"
}


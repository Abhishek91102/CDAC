package com.codearena.backend.repository;

import com.codearena.backend.entity.McqQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface McqQuestionRepository extends JpaRepository<McqQuestion,String> {
}

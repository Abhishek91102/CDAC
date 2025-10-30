package com.codearena.backend.repository;

import com.codearena.backend.entity.McqQuestionOption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface McqQuestionOptionRepository extends JpaRepository<McqQuestionOption,String> {
}

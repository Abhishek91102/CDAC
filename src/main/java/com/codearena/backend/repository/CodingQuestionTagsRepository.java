package com.codearena.backend.repository;

import com.codearena.backend.entity.CodingQuestionTags;
import com.codearena.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CodingQuestionTagsRepository extends JpaRepository<CodingQuestionTags,String> {
}

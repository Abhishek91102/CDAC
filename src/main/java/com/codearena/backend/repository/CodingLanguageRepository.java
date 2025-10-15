package com.codearena.backend.repository;

import com.codearena.backend.entity.CodingLanguage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CodingLanguageRepository extends JpaRepository<CodingLanguage,String> {
}

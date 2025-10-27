package com.codearena.backend.service;

import com.codearena.backend.dto.CodingQuestionDTO;
import com.codearena.backend.utils.constant.Difficulty;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface CodingQuestionService {
    CodingQuestionDTO createQuestion(CodingQuestionDTO dto);

    List<CodingQuestionDTO> getAllQuestions();

    CodingQuestionDTO getQuestionById(String id);

    CodingQuestionDTO updateQuestion(String id, CodingQuestionDTO dto);

    void deleteQuestion(String id);
}

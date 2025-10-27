package com.codearena.backend.serviceImpl;

import com.codearena.backend.dto.CodingQuestionDTO;
import com.codearena.backend.entity.CodingQuestion;
import com.codearena.backend.repository.CodingQuestionRepository;
import com.codearena.backend.service.CodingQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CodingQuestionServiceImpl implements CodingQuestionService {

    @Autowired
    private CodingQuestionRepository codingQuestionRepository;


    private CodingQuestionDTO toDTO(CodingQuestion question) {
        CodingQuestionDTO dto = new CodingQuestionDTO();
        dto.setId(question.getId());
        dto.setTitle(question.getTitle());
        dto.setDescription(question.getDescription());
        dto.setDifficulty(question.getDifficulty());
        dto.setPoints(question.getPoints());
        dto.setTimeLimit(question.getTimeLimit());
        dto.setStarterCode(question.getStarterCode());
//        dto.setTags(question.getTags()); // Assuming a list of strings
//        dto.setTestCases(question.getTestCases()); // Assuming you store them
        return dto;
    }

    private void updateEntityFromDTO(CodingQuestion question, CodingQuestionDTO dto) {
        question.setTitle(dto.getTitle());
        question.setDescription(dto.getDescription());
        question.setDifficulty(dto.getDifficulty());
        question.setPoints(dto.getPoints());
        question.setTimeLimit(dto.getTimeLimit());
        question.setStarterCode(dto.getStarterCode());
//        question.setTags(dto.getTags());
//        question.setTestCases(dto.getTestCases());
    }

    @Override
    public CodingQuestionDTO createQuestion(CodingQuestionDTO dto) {
        CodingQuestion question = new CodingQuestion();
        updateEntityFromDTO(question, dto);
        CodingQuestion saved = codingQuestionRepository.save(question);
        return toDTO(saved);
    }

    @Override
    public CodingQuestionDTO updateQuestion(String id, CodingQuestionDTO dto) {
        CodingQuestion question = codingQuestionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Coding question not found"));
        updateEntityFromDTO(question, dto);
        CodingQuestion updated = codingQuestionRepository.save(question);
        return toDTO(updated);
    }

    @Override
    public CodingQuestionDTO getQuestionById(String id) {
        CodingQuestion question = codingQuestionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Coding question not found"));
        return toDTO(question);
    }

    @Override
    public List<CodingQuestionDTO> getAllQuestions() {
        return codingQuestionRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteQuestion(String id) {
        CodingQuestion question = codingQuestionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Coding question not found"));
        codingQuestionRepository.delete(question);
    }

}

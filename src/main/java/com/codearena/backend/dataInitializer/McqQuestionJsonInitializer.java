package com.codearena.backend.dataInitializer;

import com.codearena.backend.dto.CodingQuestionJsonDTO;
import com.codearena.backend.dto.McqQuestionJsonDTO;
import com.codearena.backend.entity.McqQuestion;
import com.codearena.backend.entity.McqQuestionOption;
import com.codearena.backend.repository.McqQuestionOptionRepository;
import com.codearena.backend.repository.McqQuestionRepository;
import com.codearena.backend.utils.constant.Difficulty;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Component
@RequiredArgsConstructor
public class McqQuestionJsonInitializer implements CommandLineRunner {

    private final ObjectMapper objectMapper;
    @Autowired
    private  McqQuestionRepository mcqQuestionRepository;
    @Autowired
    private McqQuestionOptionRepository mcqQuestionOptionRepository;
    @Override
    public void run(String... args) throws Exception {
        if (mcqQuestionRepository.count() > 0) {
            System.out.println("✅ MCQ questions already initialized.");
            return;
        }

        InputStream inputStream = getClass()
                .getClassLoader()
                .getResourceAsStream("data/mcq-questions.json");

        if (inputStream == null) {
            throw new FileNotFoundException("❌ mcq-questions.json not found in resources/data/");
        }

        List<McqQuestionJsonDTO> questions =
                Arrays.asList(objectMapper.readValue(inputStream, McqQuestionJsonDTO[].class));

        List<McqQuestion> entities = new ArrayList<>();

        for (McqQuestionJsonDTO dto : questions) {
            McqQuestion question = new McqQuestion();
            question.setTitle(dto.getTitle());
            question.setDescription(dto.getDescription());
            question.setDifficulty(Difficulty.valueOf(dto.getDifficulty()));
            question.setPoints(dto.getPoints());
            question.setTimeLimit(dto.getTimeLimit());
            question = mcqQuestionRepository.save(question);
            // Create and set options (unidirectional)
            McqQuestion finalQuestion = question;
            List<McqQuestionOption> options = dto.getOptions().stream().map(opt -> {
                McqQuestionOption option = new McqQuestionOption();
                option.setOptionText(opt.getOptionText());
                option.setCorrect(opt.isCorrect());
                option.setMcqQuestion(finalQuestion);
                return option;
            }).toList();

            mcqQuestionOptionRepository.saveAll(options); // unidirectional: only question holds the list

        }

        mcqQuestionRepository.saveAll(entities);
        System.out.println("✅ MCQ Questions Initialized Successfully!");
    }
}
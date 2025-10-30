package com.codearena.backend.dataInitializer;

import com.codearena.backend.dto.CodingQuestionJsonDTO;
import com.codearena.backend.entity.CodingQuestion;
import com.codearena.backend.entity.CodingQuestionTags;
import com.codearena.backend.entity.TestCase;
import com.codearena.backend.repository.CodingQuestionRepository;
import com.codearena.backend.repository.CodingQuestionTagsRepository;
import com.codearena.backend.repository.TestCaseRepository;
import com.codearena.backend.utils.constant.Difficulty;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CodingQuestionJsonInitializer implements CommandLineRunner {

    @Autowired
    private  CodingQuestionRepository codingQuestionRepository;
    @Autowired
    private TestCaseRepository testCaseRepository;
    @Autowired
    private CodingQuestionTagsRepository codingQuestionTagsRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void run(String... args) throws Exception {
        if (codingQuestionRepository.count() > 0) {
            System.out.println("✅ Coding questions already initialized.");
            return;
        }

        InputStream inputStream = getClass()
                .getClassLoader()
                .getResourceAsStream("data/coding_questions.json");

        if (inputStream == null) {
            throw new FileNotFoundException("❌ coding_questions.json not found in resources/data/");
        }

        List<CodingQuestionJsonDTO> questionList =
                Arrays.asList(objectMapper.readValue(inputStream, CodingQuestionJsonDTO[].class));

        for (CodingQuestionJsonDTO dto : questionList) {
            // Step 1: Save the coding question
            CodingQuestion question = new CodingQuestion();
            question.setTitle(dto.getTitle());
            question.setDescription(dto.getDescription());
            question.setInputFormat(dto.getInputFormat());
            question.setOutputFormat(dto.getOutputFormat());
            question.setConstraints(dto.getConstraints());
            question.setDifficulty(Difficulty.valueOf(dto.getDifficulty().toUpperCase()));
            question.setPoints(dto.getPoints());
            question.setTimeLimit(dto.getTimeLimit());
            question.setMemoryLimit(dto.getMemoryLimit());
            question.setStarterCode(dto.getStarterCode());

            CodingQuestion savedQuestion = codingQuestionRepository.save(question);

            // Step 2: Save tags (if any)
            if (dto.getTags() != null && !dto.getTags().isEmpty()) {
                List<CodingQuestionTags> tags = dto.getTags().stream().map(tagName -> {
                    CodingQuestionTags tag = new CodingQuestionTags();
                    tag.setCodingQuestion(savedQuestion);
                    tag.setName(tagName);
                    return tag;
                }).toList();

                codingQuestionTagsRepository.saveAll(tags);
            }

            // Step 3: Save test cases (if any)
            if (dto.getTestCases() != null && !dto.getTestCases().isEmpty()) {
                List<TestCase> testCases = dto.getTestCases().stream().map(tcDto -> {
                    TestCase tc = new TestCase();
                    tc.setQuestion(savedQuestion);
                    tc.setInputData(tcDto.getInputData());
                    tc.setExpectedOutput(tcDto.getExpectedOutput());
                    tc.setSample(tcDto.isSample());
                    tc.setOrderIndex(tcDto.getOrderIndex());
                    tc.setExplanation(tcDto.getExplanation());
                    return tc;
                }).toList();

                testCaseRepository.saveAll(testCases);
            }
        }

        System.out.println("✅ " + questionList.size() + " coding questions loaded successfully!");
    }

}


package com.sbs.exam.sbb;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class answerRepositoryTest {

    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private QuestionRepository questionRepository;

    private static int lastSampleDataId;

    @BeforeEach
    @Test
    void beforEach() {
        crearData();
        createSampleData();
    }
    void crearData() {

        questionRepositoryTest.crearData(questionRepository);
        answerRepository.trucateTable();

    }

    void createSampleData() {

        questionRepositoryTest.createSampleData(questionRepository);

    }

    @Test
    void 저장() {
        Question q1 = questionRepository.findById(2).get();

        Answer a = new Answer();
        a.setContent("네 자동으로 생성 됩니다.");
        a.setQuestion(q1);
        a.setCreateDate(LocalDateTime.now());

        answerRepository.save(a);

    }


}

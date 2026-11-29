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
        questionRepository.disalbleForeignKey();
      //  questionRepository.truncate();
        answerRepository.truncate();
        questionRepository.ensalbleForeignKey();
    }

    void createSampleData() {

        Question q1 = Question.builder()
                .subject("sbb가 무엇인가?")
                .content("sbb로 시작하기")
                .createDate(LocalDateTime.now())
                .answerList(null)
                .build();

        Question q2 = Question.builder()
                .subject("제목2")
                .content("내용2")
                .createDate(LocalDateTime.now())
                .answerList(null)
                .build();


        questionRepository.save(q1);
        lastSampleDataId = q1.getId();

        questionRepository.save(q2);
        lastSampleDataId = q2.getId();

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

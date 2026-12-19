package com.sbs.exam.sbb;

import com.sbs.exam.sbb.answer.Answer;
import com.sbs.exam.sbb.answer.AnswerRepository;
import com.sbs.exam.sbb.question.Question;
import com.sbs.exam.sbb.question.QuestionRepository;
import com.sbs.exam.sbb.user.SiteUser;
import com.sbs.exam.sbb.user.UserRepository;
import com.sbs.exam.sbb.user.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest

public class answerRepositoryTest {

    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    private static int lastSampleDataId;

    @BeforeEach
    @Test
    void beforEach() {
        crearData();
        createSampleData();
    }
    void crearData() {
        siteUserRepositoryTest.crearData(userRepository, questionRepository, answerRepository);
    }

    void createSampleData() {

        siteUserRepositoryTest.createSampleData(userService);
        questionRepositoryTest.createSampleData(questionRepository);
        Question q1 = questionRepository.findById(1).get();

        Answer a1 = new Answer();
        a1.setContent("네 자동으로 생성 됩니다.");
        a1.setQuestion(q1);
        a1.setCreateDate(LocalDateTime.now());
        a1.setAuthor(new SiteUser(1L));
        answerRepository.save(a1);
        //boolean add = q1.getAnswerList().add(a1);
       // q1.addAnswer(a1);


        Answer a2 = new Answer();
        a2.setContent("sbb에서는 주로 스프링 관련 내용을 다룹니다.");
        a2.setQuestion(q1);
        a2.setCreateDate(LocalDateTime.now());
        a2.setAuthor(new SiteUser(2L));
        answerRepository.save(a2);
        //q1.addAnswer(a2);

    }

    @Test
    void 저장() {
        Question q = questionRepository.findById(2).get();

        Answer a = new Answer();
        a.setContent("네 자동으로 생성 됩니다.");
        a.setCreateDate(LocalDateTime.now());
        q.addAnswer(a);
        questionRepository.save(q);
    }

    @Test
    void 조회() {
        Answer a = answerRepository.findById(1).get();
        assertThat(a.getContent()).isEqualTo("네 자동으로 생성 됩니다.");
    }

    @Test
    @Transactional
    @Rollback(false)
    void question_관련된_질문들_조회() {
        Question q = questionRepository.findById(1).get();
        List<Answer> answerList = q.getAnswerList();
        assertThat(answerList.size()).isEqualTo(2);
        assertThat(answerList.get(0).getContent()).isEqualTo("네 자동으로 생성 됩니다.");
    }


}

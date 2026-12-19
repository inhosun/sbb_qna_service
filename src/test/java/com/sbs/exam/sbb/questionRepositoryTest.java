package com.sbs.exam.sbb;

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

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.IntStream;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class questionRepositoryTest {
    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private AnswerRepository answerRepository;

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
        lastSampleDataId = createSampleData(questionRepository);
    }



    public static int createSampleData(QuestionRepository questionRepository) {

        Question q1 = Question.builder()
                .subject("제목1")
                .content("내용1")
                .createDate(LocalDateTime.now())
                .author(new SiteUser(1L))
                .build();

        Question q2 = Question.builder()
                .subject("제목2")
                .content("내용2")
                .createDate(LocalDateTime.now())
                .author(new SiteUser(2L))
                .build();

        Question q3 = Question.builder()
                .subject("sbb가 무엇인가?")
                .content("sbb로 시작하기")
                .author(new SiteUser(1L))
                .createDate(LocalDateTime.now())
                .build();

        questionRepository.save(q1);
        lastSampleDataId = q1.getId();

        questionRepository.save(q2);
        lastSampleDataId = q2.getId();

        questionRepository.save(q3);
        lastSampleDataId = q3.getId();

        return q3.getId();
    }

    @Test
    void 저장() {
        Question q1 = Question.builder()
                .subject("sbb가 무엇인가?")
                .content("sbb로 시작하기")
                .createDate(LocalDateTime.now())
                .build();

        Question q2 = Question.builder()
                .subject("제목2")
                .content("내용2")
                .createDate(LocalDateTime.now())
                .build();

        questionRepository.save(q1);
        questionRepository.save(q2);

        assertThat(q1.getId()).isEqualTo(++lastSampleDataId);
        assertThat(q2.getId()).isEqualTo(++lastSampleDataId);

    }

    @Test
    void 수정() {
        assertThat(questionRepository.count()).isEqualTo(lastSampleDataId);
        Question q1 = questionRepository.findById(1).get();
        q1.setSubject("수정된 제목");
        questionRepository.save(q1);
       // assertEquals(--lastSampleDataId, questionRepository.count());
        q1 = questionRepository.findById(1).get();
        assertThat(q1.getSubject()).isEqualTo("수정된 제목");

    }
    @Test
    void 삭제() {
        assertThat(questionRepository.count()).isEqualTo(lastSampleDataId);
        Question q1 = questionRepository.findById(1).get();
        questionRepository.delete(q1);
        //assertEquals(--lastSampleDataId, questionRepository.count());
        assertThat(questionRepository.count()).isEqualTo(--lastSampleDataId);

    }
    @Test
    void findAll() {
        List<Question> all = questionRepository.findAll();
        assertThat(all.size()).isEqualTo(lastSampleDataId);
        Question q = all.get(0);
        assertThat(q.getSubject()).isEqualTo("제목1");

    }
    @Test
    void findBySubject() {
        Question q = questionRepository.findBySubject("sbb가 무엇인가?");
        assertThat(q.getId()).isEqualTo(3);
    }
    @Test
    void findBySubjectAndCcontent() {
        Question q = questionRepository.findBySubjectAndContent("sbb가 무엇인가?", "sbb로 시작하기");
        assertThat(q.getId()).isEqualTo(3);
    }
    @Test
    void findBySubjectLike() {
        List<Question> qList = questionRepository.findBySubjectLike("sbb%");
        Question q = qList.get(0);
        assertEquals("sbb가 무엇인가?", q.getSubject());
    }

    @Test
    void createManySampleDate() {
        boolean run = true;

        if(run == false) return;

        IntStream.rangeClosed(3, 300).forEach(ID -> {
            Question question = new Question();
            question.setSubject("%d번 질문 ".formatted(ID));
            question.setContent("%d번 질문의 내용".formatted(ID));
            question.setCreateDate(LocalDateTime.now());
            questionRepository.save(question);
        });
    }

}




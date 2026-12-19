package com.sbs.exam.sbb;

import com.sbs.exam.sbb.answer.AnswerRepository;
import com.sbs.exam.sbb.question.QuestionRepository;
import com.sbs.exam.sbb.user.UserRepository;
import com.sbs.exam.sbb.user.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class siteUserRepositoryTest {

    @Autowired
    private UserService userService;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private QuestionRepository questionRepository;
    
    @Autowired
    private AnswerRepository answerRepository;

    @BeforeEach
    @Test
    void beforeEach() {
        crearData();
        createSampleData();
    }

    void createSampleData() {
        userService.create("admin", "1234", "sun7474@naver2.com");
        userService.create("user1", "1234", "aaa@naver.com");
    }

    public static void createSampleData(UserService userService) {
        userService.create("admin", "1234", "sun7474@naver2.com");
        userService.create("user1", "1234", "aaa@naver.com");
    }

    private void crearData() {
        crearData(userRepository, questionRepository, answerRepository);
    }

    public  static void crearData(UserRepository userRepository,
                                  QuestionRepository questionRepository,
                                  AnswerRepository answerRepository) {
        answerRepository.deleteAll();
        answerRepository.trucateTable();

        questionRepository.deleteAll();
        questionRepository.trucateTable();

        userRepository.deleteAll();
        userRepository.trucateTable();
    }

    @Test
    @DisplayName("회원가입이 가능하다")
    void create() {
        userService.create("admin", "1234", "sun7474@naver2.com");
        userService.create("user1", "1234", "aaa@naver.com");
    }
}

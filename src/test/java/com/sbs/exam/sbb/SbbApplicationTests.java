package com.sbs.exam.sbb;

import com.sbs.exam.sbb.question.Question;
import com.sbs.exam.sbb.question.QuestionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class SbbApplicationTests {

	@Autowired
	private QuestionRepository questionRepository;

	@Test
	void contextLoads() {

		Question q1 = Question.builder()
				.subject("제목1")
				.content("내용1")
				.createDate(LocalDateTime.now())
				.answerList(null)
				.build();

		Question q2 = Question.builder()
				.subject("제목2")
				.content("내용2")
				.createDate(LocalDateTime.now())
				.answerList(null)
				.build();

		Question q3 = Question.builder()
				.subject("sbb가 무엇인가?")
				.content("sbb로 시작하기")
				.createDate(LocalDateTime.now())
				.answerList(null)
				.build();

		questionRepository.save(q1);
		questionRepository.save(q2);
		questionRepository.save(q3);
	}
	@Test
	void testJpa0() {
		questionRepository.disalbleForeignKey();
		questionRepository.truncate();
		questionRepository.ensalbleForeignKey();
	}
	@Test
	void testJpa() {
		List<Question> questionList = questionRepository.findAll();
		assertEquals(2, questionList.size());
		assertEquals("제목12", questionList.get(0).getSubject());

	}

	@Test
	void testJpa2() {
		String subject ="제목2";
		Question question = questionRepository.findBySubject(subject);
		System.out.println("question.getSubject() ::" + question.getSubject());
		assertEquals("제목2", question.getSubject());

	}

	@Test
	void testJpa3() {
		String content ="내용2";
		Question question = questionRepository.findByContent(content);
		assertEquals("내용2", question.getContent());

	}

	@Test
	void testJpa4() {

		Question question = questionRepository.findBySubjectAndContent("제목1", "내용1");
		assertEquals("제목1", question.getSubject());

	}

	@Test
	void testJpa5() {

		List<Question> question = questionRepository.findBySubjectLike("sbb%");
		assertEquals("sbb가 무엇인가?", question.get(0).getSubject());

	}

	@Test
	void testJpa6() {
		Optional<Question> question = questionRepository.findById(5);
		Question q1 =  question.orElseGet(null);
		q1.setSubject("제목1을 바꿨어요");
		q1.setContent("내용1을 바꿨어요");
		questionRepository.save(q1);
	}

	@Test
	void testJpa7() {
		assertEquals(3, questionRepository.count());
		Optional<Question> q1 = questionRepository.findById(6);
		assertTrue(q1.isPresent());
		Question question = q1.get();
		questionRepository.delete(question);
		assertEquals(2, questionRepository.count());

		questionRepository.delete(questionRepository.findById(7).orElse(null));
		assertEquals(1, questionRepository.count());

	}
}

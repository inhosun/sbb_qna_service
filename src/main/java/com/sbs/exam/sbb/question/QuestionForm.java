package com.sbs.exam.sbb.question;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
public class QuestionForm {
    @NotBlank(message = "제목을 입력하세요!")
    @Size(min = 5, message = "제목은 5자 이상 입니다.")
    private String subject;

    @NotBlank(message = "내용을 입력하세요")
    private String content;
}

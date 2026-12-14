package com.sbs.exam.sbb.answer;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
public class AnswerForm {

    @NotBlank(message = "내용을 입력하세요")
    private String content;

}

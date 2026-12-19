package com.sbs.exam.sbb.question;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND, reason ="요청한 자료를 찾을 수 없습니다")
public class DataNotFoundException extends RuntimeException {
    public DataNotFoundException(String questionNotFound) {
        super(questionNotFound);
    }
}

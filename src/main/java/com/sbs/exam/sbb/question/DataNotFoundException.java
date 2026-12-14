package com.sbs.exam.sbb.question;

public class DataNotFoundException extends RuntimeException {
    public DataNotFoundException(String questionNotFound) {
        super(questionNotFound);
    }
}

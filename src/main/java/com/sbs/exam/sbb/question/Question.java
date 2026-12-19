package com.sbs.exam.sbb.question;

import com.sbs.exam.sbb.answer.Answer;
import com.sbs.exam.sbb.user.SiteUser;
import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Builder
@AllArgsConstructor
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 200)
    private String subject;

    @Column(columnDefinition = "text")
    private String content;

    private LocalDateTime createDate;

    //@OneToMany(mappedBy = "question", cascade = CascadeType.REMOVE ,fetch = FetchType.EAGER)
    @OneToMany(mappedBy = "question", cascade = CascadeType.REMOVE ,fetch = FetchType.LAZY )
    @Builder.Default
       private List<Answer> answerList = new ArrayList<>();


    @ManyToOne
    private SiteUser author;

    public void addAnswer(Answer answer) {
        answer.setQuestion(this);
        getAnswerList().add(answer);
    }

    private LocalDateTime modifyDate;
}

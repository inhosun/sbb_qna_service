package com.sbs.exam.sbb.answer;

import com.sbs.exam.sbb.question.Question;
import com.sbs.exam.sbb.user.SiteUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Answer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDateTime createDate;

    @ManyToOne
  //  @JoinColumn(foreignKey = @ForeignKey(value = ConstraintMode.NO_CONSTRAINT))// 외래키 제거
    private Question question;

    @ManyToOne
    private SiteUser author;

    private LocalDateTime modifyDate;


}

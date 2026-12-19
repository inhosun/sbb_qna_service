package com.sbs.exam.sbb.answer;

import com.sbs.exam.sbb.question.Question;
import com.sbs.exam.sbb.question.QuestionService;
import com.sbs.exam.sbb.user.SiteUser;
import com.sbs.exam.sbb.user.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/answer")
public class AnswerController {
    private final AnswerService answerService;
    private final QuestionService questionService;
    private final UserService userService;

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create/{id}")
    public String createAnswer(Model model, @PathVariable Integer id, @Valid AnswerForm answerForm,
                               BindingResult bindingResult,
                               Principal principal) {
        SiteUser siteUser = userService.getUser(principal.getName());

        Question question = questionService.getQuestion(id);
        if(bindingResult.hasErrors()) {
            return"redirect:/question/detail/%d".formatted(id);
        }
        Answer answerList= answerService.create(question, answerForm.getContent(), siteUser);
        return"redirect:/question/detail/%d".formatted(id);
    }


}

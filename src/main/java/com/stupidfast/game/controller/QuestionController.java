package com.stupidfast.game.controller;

import com.stupidfast.game.model.GameResponse;
import com.stupidfast.game.model.Question;
import com.stupidfast.game.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class QuestionController {
    
    @Autowired
    private QuestionService questionService;
    
    @GetMapping("/question")
    public ResponseEntity<GameResponse> getRandomQuestion() {
        Question question = questionService.getRandomQuestion();
        if (question == null) {
            return ResponseEntity.ok(new GameResponse(false, "No questions available", null));
        }
        
        // Don't send the correct answer to the client
        Question sanitizedQuestion = new Question(
            question.getId(),
            question.getText(),
            null, // Don't send correct answer
            question.getTimeLimitSeconds()
        );
        
        return ResponseEntity.ok(new GameResponse(true, "Question retrieved", sanitizedQuestion));
    }
}
package com.stupidfast.game.service;

import com.stupidfast.game.model.AnswerSubmission;
import com.stupidfast.game.model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class GameServiceTest {
    
    @Mock
    private QuestionService questionService;
    
    @Mock
    private PlayerService playerService;
    
    @InjectMocks
    private GameService gameService;
    
    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    
    @Test
    public void testProcessAnswer_CorrectAnswer_Penalty() {
        // Arrange
        Question question = new Question("1", "What is 2+2?", "4", 5);
        when(questionService.getQuestionById("1")).thenReturn(question);
        
        AnswerSubmission submission = new AnswerSubmission("player1", "1", "4", System.currentTimeMillis());
        
        // Act
        int points = gameService.processAnswer(submission);
        
        // Assert
        assertEquals(-2, points); // Penalty for correct answer
    }
    
    @Test
    public void testProcessAnswer_WrongAnswer_Points() {
        // Arrange
        Question question = new Question("1", "What is 2+2?", "4", 5);
        when(questionService.getQuestionById("1")).thenReturn(question);
        
        // Simulate a response that takes more than 50% of the time limit (2.5 seconds)
        long startTime = System.currentTimeMillis() - 3000; // 3 seconds ago
        
        AnswerSubmission submission = new AnswerSubmission("player1", "1", "5", startTime);
        
        // Act
        int points = gameService.processAnswer(submission);
        
        // Assert
        assertEquals(1, points); // Points for wrong answer (no bonus for slow response)
    }
    
    @Test
    public void testProcessAnswer_SlowResponse_Penalty() throws InterruptedException {
        // Arrange
        Question question = new Question("1", "What is 2+2?", "4", 1); // 1 second
        when(questionService.getQuestionById("1")).thenReturn(question);
        
        long startTime = System.currentTimeMillis() - 1500; // 1.5 seconds ago
        
        AnswerSubmission submission = new AnswerSubmission("player1", "1", "5", startTime);
        
        // Act
        int points = gameService.processAnswer(submission);
        
        // Assert
        assertEquals(-1, points); // Penalty for slow response
    }
    
    @Test
    public void testProcessAnswer_FastWrongAnswer_BonusPoints() {
        // Arrange
        Question question = new Question("1", "What is 2+2?", "4", 5);
        when(questionService.getQuestionById("1")).thenReturn(question);
        
        // Simulate fast response (almost immediate - within 50% of time limit)
        long startTime = System.currentTimeMillis() - 1000; // 1 second ago (less than 2.5 seconds)
        
        AnswerSubmission submission = new AnswerSubmission("player1", "1", "5", startTime);
        
        // Act
        int points = gameService.processAnswer(submission);
        
        // Assert
        assertEquals(2, points); // 1 point for wrong answer + 1 bonus point for speed
    }
}
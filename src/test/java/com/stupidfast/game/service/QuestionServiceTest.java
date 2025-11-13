package com.stupidfast.game.service;

import com.stupidfast.game.model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class QuestionServiceTest {
    
    private QuestionService questionService;
    
    @BeforeEach
    public void setUp() {
        questionService = new QuestionService();
        
        // Use reflection to call the init method since it's annotated with @PostConstruct
        try {
            Method initMethod = QuestionService.class.getDeclaredMethod("init");
            initMethod.setAccessible(true);
            initMethod.invoke(questionService);
        } catch (Exception e) {
            fail("Failed to initialize QuestionService: " + e.getMessage());
        }
    }
    
    @Test
    public void testGetRandomQuestion() {
        Question question = questionService.getRandomQuestion();
        assertNotNull(question);
        assertNotNull(question.getId());
        assertNotNull(question.getText());
        // The service returns the question with correct answer, but controller sanitizes it
        assertNotNull(question.getCorrectAnswer());
        assertTrue(question.getTimeLimitSeconds() > 0);
    }
    
    @Test
    public void testGetAllQuestions() {
        List<Question> questions = questionService.getAllQuestions();
        assertFalse(questions.isEmpty());
        assertTrue(questions.size() >= 5); // We expect at least 5 sample questions
    }
    
    @Test
    public void testGetQuestionById() {
        Question question = questionService.getQuestionById("1");
        assertNotNull(question);
        assertEquals("1", question.getId());
        assertEquals("What is 2+2?", question.getText());
        assertEquals("4", question.getCorrectAnswer()); // Service should return correct answer
    }
}
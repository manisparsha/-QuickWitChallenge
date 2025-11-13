package com.stupidfast.game.service;

import com.stupidfast.game.model.Question;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuestionService {
    
    private List<Question> questionBank;
    private Random random;
    
    @PostConstruct
    public void init() {
        random = new Random();
        initializeQuestionBank();
    }
    
    private void initializeQuestionBank() {
        questionBank = new ArrayList<>();
        
        // Sample questions - in a real app, this would come from a database
        questionBank.add(new Question("1", "What is 2+2?", "4", 5));
        questionBank.add(new Question("2", "What color is the sky?", "blue", 5));
        questionBank.add(new Question("3", "How many days are in a week?", "7", 5));
        questionBank.add(new Question("4", "What is the capital of France?", "Paris", 7));
        questionBank.add(new Question("5", "What is 10 divided by 2?", "5", 5));
        questionBank.add(new Question("6", "How many seconds are in a minute?", "60", 7));
        questionBank.add(new Question("7", "What is the opposite of hot?", "cold", 5));
        questionBank.add(new Question("8", "How many legs does a spider have?", "8", 5));
    }
    
    public Question getRandomQuestion() {
        if (questionBank.isEmpty()) {
            return null;
        }
        int index = random.nextInt(questionBank.size());
        return questionBank.get(index);
    }
    
    public Question getQuestionById(String id) {
        return questionBank.stream()
                .filter(q -> q.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    public List<Question> getAllQuestions() {
        return new ArrayList<>(questionBank);
    }
}
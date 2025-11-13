package com.stupidfast.game.service;

import com.stupidfast.game.model.AnswerSubmission;
import com.stupidfast.game.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GameService {
    
    @Autowired
    private QuestionService questionService;
    
    @Autowired
    private PlayerService playerService;
    
    /**
     * Process a player's answer submission
     * @param submission The answer submission
     * @return Score points awarded (can be negative for penalties)
     */
    public int processAnswer(AnswerSubmission submission) {
        Question question = questionService.getQuestionById(submission.getQuestionId());
        if (question == null) {
            return 0; // Invalid question
        }
        
        long timeTaken = System.currentTimeMillis() - submission.getSubmissionTime();
        int timeLimitMs = question.getTimeLimitSeconds() * 1000;
        
        // Check if response was too slow
        if (timeTaken > timeLimitMs) {
            // Penalty for slow response
            playerService.updatePlayerScore(submission.getPlayerId(), -1);
            return -1;
        }
        
        // Check if answer is correct
        boolean isCorrect = question.getCorrectAnswer().equalsIgnoreCase(submission.getAnswer());
        
        if (isCorrect) {
            // Penalty for correct answer (we want wrong answers!)
            playerService.updatePlayerScore(submission.getPlayerId(), -2);
            return -2;
        } else {
            // Award points for wrong answer
            int points = 1;
            
            // Bonus for fast response
            if (timeTaken < (timeLimitMs * 0.5)) {
                points += 1; // Bonus point for fast response
            }
            
            playerService.updatePlayerScore(submission.getPlayerId(), points);
            return points;
        }
    }
    
    public void resetPlayerGame(String playerId) {
        playerService.resetPlayerScore(playerId);
    }
}
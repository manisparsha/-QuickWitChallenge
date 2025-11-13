package com.stupidfast.game.model;

public class AnswerSubmission {
    private String playerId;
    private String questionId;
    private String answer;
    private long submissionTime; // timestamp when answer was submitted
    
    public AnswerSubmission() {}
    
    public AnswerSubmission(String playerId, String questionId, String answer, long submissionTime) {
        this.playerId = playerId;
        this.questionId = questionId;
        this.answer = answer;
        this.submissionTime = submissionTime;
    }
    
    // Getters and setters
    public String getPlayerId() {
        return playerId;
    }
    
    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }
    
    public String getQuestionId() {
        return questionId;
    }
    
    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }
    
    public String getAnswer() {
        return answer;
    }
    
    public void setAnswer(String answer) {
        this.answer = answer;
    }
    
    public long getSubmissionTime() {
        return submissionTime;
    }
    
    public void setSubmissionTime(long submissionTime) {
        this.submissionTime = submissionTime;
    }
}
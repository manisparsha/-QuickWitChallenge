package com.stupidfast.game.model;

public class Question {
    private String id;
    private String text;
    private String correctAnswer;
    private int timeLimitSeconds;

    public Question() {}

    public Question(String id, String text, String correctAnswer, int timeLimitSeconds) {
        this.id = id;
        this.text = text;
        this.correctAnswer = correctAnswer;
        this.timeLimitSeconds = timeLimitSeconds;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public int getTimeLimitSeconds() {
        return timeLimitSeconds;
    }

    public void setTimeLimitSeconds(int timeLimitSeconds) {
        this.timeLimitSeconds = timeLimitSeconds;
    }
}
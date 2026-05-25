package com.aakash.ai;

public class TriviaRequest {
    private String question;

    public TriviaRequest() {
    }

    public TriviaRequest(String question) {
        this.question = question;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }
}


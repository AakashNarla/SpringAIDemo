package com.aakash.ai;


public class TriviaResponse {
    private String question;
    private String answer;
    private long timestamp;

    public TriviaResponse() {
    }

    public TriviaResponse(String question, String answer) {
        this.question = question;
        this.answer = answer;
        this.timestamp = System.currentTimeMillis();
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}


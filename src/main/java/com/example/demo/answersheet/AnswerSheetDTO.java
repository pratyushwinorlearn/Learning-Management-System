package com.example.demo.answersheet;

import java.util.List;

public class AnswerSheetDTO {
    private String examTitle;
    private int score;
    private int totalMarks;
    private List<QuestionAnswerDTO> questions;

    public AnswerSheetDTO(String examTitle, int score, int totalMarks, List<QuestionAnswerDTO> questions) {
        this.examTitle = examTitle;
        this.score = score;
        this.totalMarks = totalMarks;
        this.questions = questions;
    }

    // Getters and setters
    public String getExamTitle() {
        return examTitle;
    }

    public void setExamTitle(String examTitle) {
        this.examTitle = examTitle;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(int totalMarks) {
        this.totalMarks = totalMarks;
    }

    public List<QuestionAnswerDTO> getQuestions() {
        return questions;
    }

    public void setQuestions(List<QuestionAnswerDTO> questions) {
        this.questions = questions;
    }
}

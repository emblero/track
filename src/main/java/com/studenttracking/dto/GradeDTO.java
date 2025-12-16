package com.studenttracking.dto;

import java.time.LocalDate;

/**
 * DTO для оценки
 */
public class GradeDTO {
    private Long id;
    private String practicalWorkTitle;
    private int score;
    private LocalDate submissionDate;

    public GradeDTO() {
    }

    public GradeDTO(Long id, String practicalWorkTitle, int score, LocalDate submissionDate) {
        this.id = id;
        this.practicalWorkTitle = practicalWorkTitle;
        this.score = score;
        this.submissionDate = submissionDate;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPracticalWorkTitle() {
        return practicalWorkTitle;
    }

    public void setPracticalWorkTitle(String practicalWorkTitle) {
        this.practicalWorkTitle = practicalWorkTitle;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public LocalDate getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(LocalDate submissionDate) {
        this.submissionDate = submissionDate;
    }
}



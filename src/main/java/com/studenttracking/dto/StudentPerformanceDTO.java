package com.studenttracking.dto;

import java.util.List;

/**
 * DTO для отображения успеваемости студента
 */
public class StudentPerformanceDTO {
    private Long studentId;
    private String fullName;
    private String groupName;
    private double averageScore;
    private int achievementsCount;
    private List<GradeDTO> grades;

    public StudentPerformanceDTO() {
    }

    public StudentPerformanceDTO(Long studentId, String fullName, String groupName, 
                                 double averageScore, int achievementsCount, List<GradeDTO> grades) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.groupName = groupName;
        this.averageScore = averageScore;
        this.achievementsCount = achievementsCount;
        this.grades = grades;
    }

    // Getters and Setters
    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(double averageScore) {
        this.averageScore = averageScore;
    }

    public int getAchievementsCount() {
        return achievementsCount;
    }

    public void setAchievementsCount(int achievementsCount) {
        this.achievementsCount = achievementsCount;
    }

    public List<GradeDTO> getGrades() {
        return grades;
    }

    public void setGrades(List<GradeDTO> grades) {
        this.grades = grades;
    }
}



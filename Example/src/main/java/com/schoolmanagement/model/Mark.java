package com.schoolmanagement.model;

public class Mark {
    private int studentId;
    private int courseId;
    private String exam;
    private int score;

    // Constructor
    public Mark(int studentId, int courseId, String exam, int score) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.exam = exam;
        this.score = score;
    }

    // Getters (Important: exact names)
    public int getStudentId() { return studentId; }
    public int getCourseId() { return courseId; }
    public String getExam() { return exam; }
    public int getScore() { return score; }

    // Setters (optional)
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }
    public void setExam(String exam) { this.exam = exam; }
    public void setScore(int score) { this.score = score; }
}

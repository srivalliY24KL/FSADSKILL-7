package com.university.course.entity;

import jakarta.validation.constraints.*;

public class Course {

    private int courseId;

    @NotBlank(message = "Title must not be blank")
    private String title;

    @Min(value = 1, message = "Duration must be at least 1")
    private int duration;  // in weeks

    @DecimalMin(value = "0.0", inclusive = false, message = "Fee must be greater than 0")
    private double fee;

    // ── Constructors ──────────────────────────────────────────────────────────

    public Course() {}

    public Course(int courseId, String title, int duration, double fee) {
        this.courseId = courseId;
        this.title    = title;
        this.duration = duration;
        this.fee      = fee;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public int getCourseId()            { return courseId; }
    public void setCourseId(int id)     { this.courseId = id; }

    public String getTitle()            { return title; }
    public void setTitle(String title)  { this.title = title; }

    public int getDuration()            { return duration; }
    public void setDuration(int d)      { this.duration = d; }

    public double getFee()              { return fee; }
    public void setFee(double fee)      { this.fee = fee; }

    @Override
    public String toString() {
        return "Course{courseId=" + courseId +
               ", title='" + title + '\'' +
               ", duration=" + duration +
               ", fee=" + fee + '}';
    }
}

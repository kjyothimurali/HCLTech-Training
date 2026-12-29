package com.cvr.studentapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity(name="course")
public class Course {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long course_id;
    @NotBlank(message="Title is mandatory")
    @Size(min=2,max=50,message="Title should be between 2 and 50 characters")
    private String title;
    @Min(value=1,message="Credits should be greater than 0")
    @Max(value=10,message="Credits should be less than or equal to 10")
    private Integer credits;


    public Course() {
    }
    public Course(String title, Integer credits) {
        this.title = title;
        this.credits = credits;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public long getCourseId() {
        return course_id;
    }

    public void setCourseId(long course_id) {
        this.course_id = course_id;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }
}

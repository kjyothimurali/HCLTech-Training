package com.cvr.studentapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity(name="student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long student_Id;
    @NotBlank(message="Name is mandatory")
    @Size(min=2,max=50,message="Name should be between 2 and 50 characters")
    private String name;
    @NotNull(message="Age is mandatory")
    @Min(value=18,message="Age should be greater than or equal to 18")
    @Max(value=20,message="Age should be less than or equal to 20")
    private Integer age;
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
    public Student(){}
    public long getStudentId() {
        return student_Id;
    }
    public Student(String name, Integer age, Course course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }
    public String getName() {
        return name;
    }
    public Integer getAge() {
        return age;
    }
    public void setStudentId(long studentId) {
        this.student_Id = studentId;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(Integer age) {
        this.age = age;
    }
    public Course getCourse() {
        return course;
    }
    public void setCourse(Course course) {
        this.course = course;
    }
}

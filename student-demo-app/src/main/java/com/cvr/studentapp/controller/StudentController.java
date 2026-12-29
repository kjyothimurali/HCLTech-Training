package com.cvr.studentapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cvr.studentapp.exceptions.StudentNotFoundException;
import com.cvr.studentapp.model.Student;
import com.cvr.studentapp.service.StudentService;

import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.RequestParam;

import com.cvr.studentapp.exceptions.CourseNotFoundException;
import com.cvr.studentapp.model.Course;
import com.cvr.studentapp.service.CourseService;

import jakarta.validation.Valid;



@Tag(name = "Student Controller", description = "Controller for managing students")
@RestController
@RequestMapping("/students")
public class StudentController {
    private StudentService studentService;
    private CourseService courseService;
    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }
    @PostMapping
    public ResponseEntity<Student> saveStudent(@Valid @RequestBody Student student) {   
        Student res=studentService.saveStudent(student);    
        Course course = courseService.findCourseById(student.getCourse().getCourseId()).orElse(null);
        if(course!=null){
            res.setCourse(course);
        }
        return ResponseEntity.ok(res);
        // return new ResponseEntity<Student>(res,HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Student>> findAllStudents() {
        return ResponseEntity.ok(studentService.findAllStudents());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Student> findStudentById(@PathVariable long id) {
        Optional<Student> student=studentService.findStudentById(id);
        if(student.isPresent()){
            return ResponseEntity.ok(student.get());
        }
        else{
            throw new StudentNotFoundException("Student not found with id: "+id);
            }
        
    }
    @GetMapping("/name/{name}")
    public ResponseEntity<Student> findStudentByName(@PathVariable String name) {
        Optional<Student> student = studentService.findStudentByName(name);
        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            throw new StudentNotFoundException("Student not found with name: " + name);
        }
    }
    @GetMapping("/age/{age}")
    public ResponseEntity<List<Student>> findStudentsByAge(@PathVariable Integer age) {
        List<Student> students = studentService.findStudentsByAgeLessThanEqual(age);
        return ResponseEntity.ok(students);
    }
    
    
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<String> handleStudentNotFound(StudentNotFoundException ex) {
        return new ResponseEntity<String>(ex.getMessage(),HttpStatus.NOT_FOUND);
    }
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<Student>> findStudentsByCourse(@PathVariable long courseId) {
        Optional<Course> course = courseService.findCourseById(courseId);
        if (!course.isPresent()) {
            throw new CourseNotFoundException("Course not found with id: " + courseId);
        }
        List<Student> students = studentService.findStudentsByCourse(course.get());
        return ResponseEntity.ok(students);
    }

}

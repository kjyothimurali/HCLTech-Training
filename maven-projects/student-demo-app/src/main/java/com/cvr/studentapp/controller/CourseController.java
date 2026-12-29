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

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import com.cvr.studentapp.exceptions.CourseNotFoundException;
import com.cvr.studentapp.model.Course;
import com.cvr.studentapp.service.CourseService;



@Tag(name = "Course Controller", description = "Controller for managing courses")
@RestController
@RequestMapping("/courses")
public class CourseController {
    private CourseService courseService;
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }
    @PostMapping
    public ResponseEntity<Course> saveCourse(@Valid @RequestBody Course course) {   
        Course res=courseService.saveCourse(course);     
        return ResponseEntity.ok(res);
        // return new ResponseEntity<Course>(res,HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Course>> findAllCourses() {
        return ResponseEntity.ok(courseService.findAllCourses());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Course> findCourseById(@PathVariable long id) {
        Optional<Course> course=courseService.findCourseById(id);
        if(course.isPresent()){
            return ResponseEntity.ok(course.get());
        }
        else{
            throw new CourseNotFoundException("Course not found with id: "+id);
            }
        
    }
    @GetMapping("/name/{name}")
    public ResponseEntity<Course> findCourseByName(@PathVariable String name) {
        Optional<Course> course = courseService.findCourseByName(name);
        if (course.isPresent()) {
            return ResponseEntity.ok(course.get());
        } else {
            throw new CourseNotFoundException("Course not found with name: " + name);
        }
    }
    @GetMapping("/credits/{credits}")
    public ResponseEntity<List<Course>> findCoursesByCredits(@PathVariable Integer credits) {
        List<Course> courses = courseService.findCoursesByCreditsLessThanEqual(credits);
        return ResponseEntity.ok(courses);
    }
    
    
    @ExceptionHandler(CourseNotFoundException.class)
    public ResponseEntity<String> handleCourseNotFound(CourseNotFoundException ex) {
        return new ResponseEntity<String>(ex.getMessage(),HttpStatus.NOT_FOUND);
    }

}

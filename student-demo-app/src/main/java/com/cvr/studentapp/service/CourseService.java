package com.cvr.studentapp.service;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cvr.studentapp.exceptions.CourseNotFoundException;
import com.cvr.studentapp.model.Course;
import com.cvr.studentapp.repository.CourseRepository;
@Service
public class CourseService {
    private CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }
    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }
    public List<Course> findAllCourses() {
        return courseRepository.findAll();
    }
    public Optional<Course> findCourseById(long courseId) {
        Optional<Course> course = courseRepository.findById(courseId);
        if (course.isPresent()) {
            return course;
        } else {
            throw new CourseNotFoundException("Course not found with id: " + courseId);
        }
    }
    public Optional<Course> findCourseByName(String name) {
        return courseRepository.findByTitle(name);
    }
    public List<Course> findCoursesByCreditsLessThanEqual(Integer credits) {
        return courseRepository.findByCreditsLessThanEqual(credits);
    }

}

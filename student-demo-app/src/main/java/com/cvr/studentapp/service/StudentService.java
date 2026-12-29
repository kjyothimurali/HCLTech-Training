package com.cvr.studentapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cvr.studentapp.model.Student;
import com.cvr.studentapp.repository.CourseRepository;
import com.cvr.studentapp.repository.StudentRepository;

import jakarta.transaction.Transactional;
@Service
public class StudentService {
    private StudentRepository studentRepository;
    private CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }
    @Transactional
    public Student saveStudent(Student student) {
    return studentRepository.save(student);
}
    public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }
    public Optional<Student> findStudentById(long studentId) {
        return studentRepository.findById(studentId);
    }
    public Optional<Student> findStudentByName(String name) {
        return studentRepository.findByName(name);
    }
    public List<Student> findStudentsByAgeLessThanEqual(Integer age) {
        return studentRepository.findByAgeLessThanEqual(age);
    }
    @Transactional
    public List<Student> findStudentsByCourse(com.cvr.studentapp.model.Course course) {
        return studentRepository.findByCourse(course);
    }

}

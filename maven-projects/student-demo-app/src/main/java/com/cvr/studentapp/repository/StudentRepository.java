package com.cvr.studentapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cvr.studentapp.model.Course;
import com.cvr.studentapp.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByName(String name);
    List<Student> findByAgeLessThanEqual(Integer age);
    List<Student> findByCourse(Course course);

    public Optional<Student> findById(long studentId);
}

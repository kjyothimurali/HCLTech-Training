package com.cvr.studentapp.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cvr.studentapp.model.Course;
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> findByTitle(String title);
    public List<Course> findByCreditsLessThanEqual(Integer credits);
}

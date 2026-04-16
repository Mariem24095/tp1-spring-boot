package com.example.tp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.tp.Course;
public interface CourseRepository extends JpaRepository<Course, Long> {
}
package com.abhishek.StudentSpringBootJpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhishek.StudentSpringBootJpa.model.Course;

public interface CourseRepository
extends JpaRepository<Course, Integer> {
}

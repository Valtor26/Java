package com.abhishek.StudentSpringBootJpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhishek.StudentSpringBootJpa.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

}

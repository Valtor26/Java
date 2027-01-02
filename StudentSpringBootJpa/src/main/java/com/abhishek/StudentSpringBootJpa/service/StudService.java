package com.abhishek.StudentSpringBootJpa.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhishek.StudentSpringBootJpa.model.Course;
import com.abhishek.StudentSpringBootJpa.model.Student;
import com.abhishek.StudentSpringBootJpa.repo.CourseRepository;
import com.abhishek.StudentSpringBootJpa.repo.StudentRepository;

@Service
public class StudService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    public Student saveStudent() {

        Student s1 = new Student();
        s1.setName("Abhishek");

        Course c1 = new Course();
        c1.setName("Java");

        Course c2 = new Course();
        c2.setName("Spring Boot");

        // Establish relationships
        s1.getCourses().add(c1);
        s1.getCourses().add(c2);

        c1.getStudents().add(s1);
        c2.getStudents().add(s1);

        // Save
        courseRepository.save(c1);
        courseRepository.save(c2);

        return studentRepository.save(s1);
    }
}

package com.abhishek.StudentSpringBootJpa.service;

import com.abhishek.StudentSpringBootJpa.model.Student;
import com.abhishek.StudentSpringBootJpa.repo.StudentRepository;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
	
	@Autowired
	StudentRepository repo;
	
	public List<Student> getStudents(){
		return repo.findAll();
	}

	public Student getStudentById(int usn) {
		return repo.findById(usn).orElse(new Student());
	}

	public void addStudent(Student stud) {
		repo.save(stud);
	}

	public void updateStudent(Student stud) {
		repo.save(stud);
	}

	public void deleteStudent(int usn) {
		repo.deleteById(usn);
	}
	
	
}

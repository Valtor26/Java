package com.abhishek.StudentSpringBootJpa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abhishek.StudentSpringBootJpa.model.Student;
import com.abhishek.StudentSpringBootJpa.service.StudService;
import com.abhishek.StudentSpringBootJpa.service.StudentService;

import java.util.*;

@RestController
public class StudentController {
	
	@Autowired
	StudentService service;
	
	@Autowired
	StudService serv;
	
	@GetMapping("/students")
	public List<Student> getStudents(){
		return service.getStudents();
	}
	
	@GetMapping("/students/{usn}")
	public Student getStudent(@PathVariable int usn) {
		return service.getStudentById(usn);
	}
	
//	@PostMapping("/students")
//	public void addStudent(@RequestBody Student stud) {
//		service.addStudent(stud);
//	}
	
	@PostMapping("/students")
	public Student saveStudent() {
		return serv.saveStudent();
	}
	
	@PutMapping("/students")
	public void updateStudent(@RequestBody Student stud) {
		service.updateStudent(stud);
	}
	
	@DeleteMapping("/students/{usn}")
	public void deleteStudent(@PathVariable int usn) {
		service.deleteStudent(usn);
	}
}

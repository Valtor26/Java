package com.abhishek;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentResource 
{
	private final StudentRepository repo;
	
	public StudentResource(StudentRepository repo) {
		this.repo = repo;
	}
	@GetMapping("/students")
	public List<Student> getStudents(){
		return repo.findAll();
	}
}

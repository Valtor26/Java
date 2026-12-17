package com.abhishek;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentResource 
{
	@GetMapping("students")
	public List<Student> getStudents(){
		List<Student> students = new ArrayList<>();
		
		Student s1 = new Student();
		s1.setUsn(400);
		s1.setName("Abhishek");
		s1.setCgpa(8.46);
		
		Student s2 = new Student();
		s2.setUsn(420);
		s2.setName("Satwik");
		s2.setCgpa(8.5);
		
		students.add(s1);
		students.add(s2);
		
		return students;
	}
}

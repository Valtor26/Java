package com.abhishek.StudentSpringBoot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.abhishek.StudentSpringBoot.model.Student;
import com.abhishek.StudentSpringBoot.repo.StudentRepo;

@SpringBootApplication
public class StudentSpringBootApplication {

	public static void main(String[] args) {
		
		// Get the container
		ApplicationContext context = SpringApplication.run(StudentSpringBootApplication.class, args);
		
		Student s1 = context.getBean(Student.class);
		
		s1.setUsn(400);
		s1.setName("Abhishek");
		s1.setEmail("aks@mail.com");
		
		StudentRepo repo = context.getBean(StudentRepo.class);
		
		repo.save(s1);
		
		System.out.println(repo.getAll());
	}

}

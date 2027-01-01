package com.abhishek.StudentSpringBootJpa.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Component
@Entity
public class Student {
	@Id
	private int usn;
	private String name;
	private String email;
	
	public int getUsn() {
		return usn;
	}
	public void setUsn(int usn) {
		this.usn = usn;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "Student [usn=" + usn + ", name=" + name + ", email=" + email + "]";
	}
	
	@ManyToOne
	@JoinColumn(name = "dept_id")
	private Department department;
}

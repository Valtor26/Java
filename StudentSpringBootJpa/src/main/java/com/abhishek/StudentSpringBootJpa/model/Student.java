package com.abhishek.StudentSpringBootJpa.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import java.util.*;

@Component
@Entity
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int usn;
	private String name;
	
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

	@Override
	public String toString() {
		return "Student [usn=" + usn + ", name=" + name + "]";
	}
	
	@ManyToOne
	@JoinColumn(name = "dept_id")
	private Department department;
	
	@OneToOne(mappedBy = "student")
	private ParentInfo info;
	
	@ManyToMany
	@JoinTable(name = "student_course" , 
			   joinColumns = @JoinColumn(name="student_id"), 
			   inverseJoinColumns = @JoinColumn(name="course_id")
			  )
	private List<Course> courses = new ArrayList();

	public Department getDepartment() {
		return department;
	}
	public void setDepartment(Department department) {
		this.department = department;
	}
	public ParentInfo getInfo() {
		return info;
	}
	public void setInfo(ParentInfo info) {
		this.info = info;
	}
	public List<Course> getCourses() {
		return courses;
	}
	public void setCourses(List<Course> courses) {
		this.courses = courses;
	}
}

package com.abhishek.StudentSpring;

public class Student {
	private Abhi abhi;
	
	
	public Student(Abhi abhi) {
		this.abhi = abhi;
		System.out.println("Student para constructor");
	}

	public Abhi getAbhi() {
		return abhi;
	}

	public void setAbhi(Abhi abhi) {
		this.abhi = abhi;
	}

	public Student() {
		System.out.println("Student default constructor");
	}
	
	public void isPresent() {
		abhi.build();
		System.out.println("The student is present");
	}
}

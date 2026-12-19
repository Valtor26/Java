package com.abhishek.DemoSpring;


public class Dev {
	
	Laptop laptop;
	public Laptop getLaptop() {
		return laptop;
	}
	public void setLaptop(Laptop laptop) {
		this.laptop = laptop;
	}
	private int age;
	
	public Dev(int age) {
		this.age = age;
		System.out.println("Parameterized cons");
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public Dev() {
		System.out.println("Dev default constructor");
	}
	public void build() {
		laptop.compile();
		System.out.println("Working on awesome project");
	}
}

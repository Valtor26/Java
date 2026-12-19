package com.abhishek.myApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {
	
	@Autowired // field injections
	private Computer comp;
	
//	public Dev(Laptop lap) { // constructor injection
//		this.lap = lap;
//	}
	
//	@Autowired
//	public void setLaptop(Laptop lap) { // Setter injection
//		this.lap = lap;
//	}
	
	public void build() {
		comp.compile();
		System.out.println("Working on awesome project");
	}
}

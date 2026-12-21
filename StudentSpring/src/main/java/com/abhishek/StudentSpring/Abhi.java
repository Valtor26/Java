package com.abhishek.StudentSpring;

public class Abhi {
	private int usn;
	public int getUsn() {
		return usn;
	}

//	public void setUsn(int usn) {
//		this.usn = usn;
//	}
	
	public Abhi(int usn) {
		this.usn = usn;
	}

	public Abhi() {
		System.out.println("Abhi default constructor");
	}
	
	public void build() {
		System.out.println("building");
	}
}

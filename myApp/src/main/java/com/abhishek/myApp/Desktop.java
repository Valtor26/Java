package com.abhishek.myApp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary // in case of multiple beans, this class will be preferred
public class Desktop implements Computer{
	public void compile() {
		System.out.println("Compiling with 404 bugs on desktop");
	}
}

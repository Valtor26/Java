package com.abhishek.StudentSpring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
  public static void main(String[] args) {
    ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
    
    Student s1 = (Student) context.getBean("student");
    
    Abhi a = (Abhi) context.getBean("abhi1");
    
    System.out.println(a.getUsn());
    
    s1.isPresent();
  }
}

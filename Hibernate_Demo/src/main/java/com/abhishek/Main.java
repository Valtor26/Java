package com.abhishek;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

	public static void main(String[] args) {
		Alien a1 = new Alien();
		a1.setAid(103);
		a1.setAname("Satwik");
		a1.setTech("C++");
		
		// Create a hibernate configuration
		Configuration config = new Configuration();
		
		// "Hey Hibernate, I want you to manage the Alien class."
		config.addAnnotatedClass(com.abhishek.Alien.class);
		
		
		config.configure();
		SessionFactory factory = config.buildSessionFactory();
		
		Session session = factory.openSession();
		
		// Inserting data
//		Transaction transaction = session.beginTransaction();
		
//		session.persist(a1);
		
//		transaction.commit();
		
		
		// Fetching data
//		Alien a = session.find(Alien.class, 102); // eager loading
//		Alien a = session.byId(Alien.class).getReference(102); // lazy loading
//		System.out.println(a);
		
		
		//Updating data
//		Transaction transaction = session.beginTransaction();
//		session.merge(a1); // finds and update if present or else create the data if not found
//		transaction.commit();
		
		
		// Deleting data
		Transaction transaction = session.beginTransaction();
		Alien a = session.find(Alien.class, 103);
		session.remove(a);
		transaction.commit();
		
		
		session.close();
		factory.close();
	}

}

package com.hibernate.practice.mapping.relations;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MappingRelations {

	public static void main(String[] args) {

		Students student = new Students();
		student.setRollno(1);
		student.setName("Prathamesh");
		student.setMarks(50);

		Laptops laptop = new Laptops();
		laptop.setLid(101);
		laptop.setLname("Dell");

		student.getLaptop().add(laptop);

		Configuration cfg = new Configuration().configure().addAnnotatedClass(Students.class)
				.addAnnotatedClass(Laptops.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();

		Transaction tx = session.beginTransaction();
		session.persist(student);
		session.persist(laptop);
		tx.commit();
	}
}

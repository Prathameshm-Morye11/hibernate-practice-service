package com.hibernate.practice.cache.hibernate.query;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class hibernateQuery1 {

	public static void main(String[] args) {

		Configuration cfg = new Configuration().configure().addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();

		Session session = sf.openSession();

		Transaction tx = session.beginTransaction();
		Query q1 = session.createQuery("from Employee");
		List<Employee> fetchDetails1 = q1.list();
		for (Employee e : fetchDetails1) {
			System.out.println(e);
		}

		Query q2 = session.createQuery("from Employee where eid=7");
		Employee fetchDetails2 = (Employee) q2.uniqueResult();
		System.out.println("Output 2==>" + fetchDetails2);

		Query q3 = session.createQuery("from Employee where salary > 9000");
		List<Employee> fetchDetails3 = q3.list();
		for (Employee e : fetchDetails3) {
			System.out.println(e);
		}

//		Random random = new Random();
//		for (int i = 1; i < 50; i++) {
//			Employee e = new Employee();
//			e.setEid(i);
//			e.setName("Name " + i);
//			e.setSalary(random.nextInt(10000));
//			session.persist(e);
//		}

		tx.commit();

	}

}

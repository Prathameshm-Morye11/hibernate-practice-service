package com.hibernate.practice.cache.hibernate.query;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class hibernateQuery2 {

	public static void main(String[] args) {

		Configuration cfg = new Configuration().configure().addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();

		Session session = sf.openSession();

		Transaction tx = session.beginTransaction();

		// 1. Find the columns value from table
//		Query q1 = session.createQuery("select eid, name,salary from Employee");
//		List<Object[]> fetchDetails1 = (List<Object[]>) q1.list();
//
//		for (Object[] empl : fetchDetails1) {
//			System.out.println(empl[0] + ":" + empl[1] + ":" + empl[2]);
//		}

		// 2. Find the details using condition
//		Query q2 = session.createQuery("select eid, name,salary from Employee where salary > 9000");
//		List<Object[]> fetchDetails2 = (List<Object[]>) q2.list();
//
//		for (Object[] empl : fetchDetails2) {
//			System.out.println(empl[0] + ":" + empl[1] + ":" + empl[2]);
//		}

		// 3. Find the details using condition
//		Query q3 = session.createQuery("select eid, name,salary from Employee where eid=45");
//		Object[] fetchDetails3 = (Object[]) q3.uniqueResult();
//
//		System.out.println(fetchDetails3[0] + ":" + fetchDetails3[1] + ":" + fetchDetails3[2]);

		// 4. Find the details using Variable
//		int b = 9000;
//		Query q4 = session.createQuery("select eid, name,salary from Employee where salary >" + b);
//		List<Object[]> fetchDetails4 = (List<Object[]>) q4.list();
//
//		for (Object[] empl : fetchDetails4) {
//			System.out.println(empl[0] + ":" + empl[1] + ":" + empl[2]);
//		}

		// 5. Find the details using Variable
		int b = 9000;
		Query q4 = session.createQuery("select eid, name,salary from Employee where salary > : b");
		q4.setParameter("b", b);
		List<Object[]> fetchDetails4 = (List<Object[]>) q4.list();

		for (Object[] empl : fetchDetails4) {
			System.out.println(empl[0] + ":" + empl[1] + ":" + empl[2]);
		}
		tx.commit();
	}

}

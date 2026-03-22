package com.hibernate.practice.cache.hibernate.query;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import jakarta.persistence.Tuple;

public class HibernateQuery3 {

	public static void main(String[] args) {

		Configuration cfg = new Configuration().configure().addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();

		Session session = sf.openSession();

		Transaction tx = session.beginTransaction();

		Query<Tuple> query = session.createNativeQuery("Select eid, name, salary from Employee where salary > 9000",
				Tuple.class);

		List<Tuple> result = query.getResultList();

		for (Tuple t : result) {
			Integer id = t.get("eid", Integer.class);
			String name = t.get("name", String.class);
			Integer salary = t.get("salary", Integer.class);

			System.out.println(id + " " + name + " " + salary);
		}
	}
}

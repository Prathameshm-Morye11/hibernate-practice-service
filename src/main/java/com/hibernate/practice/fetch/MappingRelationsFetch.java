package com.hibernate.practice.fetch;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MappingRelationsFetch {

	public static void main(String[] args) {

		AlienFetch alienFetch = new AlienFetch();
		alienFetch.setAid(1);
		alienFetch.setAname("Mayank");

		LaptopFetch laptopFetch = new LaptopFetch();
		laptopFetch.setLid(105);
		laptopFetch.setBrand("Lenovo");
		laptopFetch.setPrice(5000);
		laptopFetch.setAlienFetch(alienFetch);

		Configuration cfg = new Configuration().configure().addAnnotatedClass(AlienFetch.class)
				.addAnnotatedClass(LaptopFetch.class);

		SessionFactory sf = cfg.buildSessionFactory();

		Session session = sf.openSession();

		Transaction tx = session.beginTransaction();

		AlienFetch fetchAlien = session.get(AlienFetch.class, 1);
		System.out.println(fetchAlien.getAname());
//		session.persist(alienFetch);
//		session.persist(laptopFetch);

		tx.commit();
	}
}

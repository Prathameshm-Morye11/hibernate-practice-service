package com.hibernate.practice.cache.hibernate.query;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HibernateObjectState {

	public static void main(String[] args) {

		Configuration cfg = new Configuration().configure().addAnnotatedClass(Laptop.class);

		SessionFactory sf = cfg.buildSessionFactory();

		Session session = sf.openSession();

		Transaction tx = session.beginTransaction();

		Laptop l = new Laptop();
		l.setLid(2);
		l.setBrand("Lenovo");
		l.setPrice(800);

		session.persist(l);
		l.setPrice(700);
		
		session.getTransaction().commit();
		
		session.detach(l);
		l.setPrice(600);

		
	}
}

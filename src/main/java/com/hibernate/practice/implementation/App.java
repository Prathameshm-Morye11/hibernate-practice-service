package com.hibernate.practice.implementation;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.practice.entity.Alien;

public class App {

	public static void main(String[] args) {

		Alien alien = new Alien();
		alien.setAid(105);
		alien.setAname("Seria");
		alien.setColor("White");

		Configuration cfg = new Configuration().configure().addAnnotatedClass(Alien.class);

		SessionFactory sf = cfg.buildSessionFactory();

		Session session = sf.openSession();

		Alien find_alien = (Alien) session.get(Alien.class, 101);

		System.out.println(find_alien);
		Transaction tx = session.beginTransaction();
		session.persist(alien);
		tx.commit();
	}
}

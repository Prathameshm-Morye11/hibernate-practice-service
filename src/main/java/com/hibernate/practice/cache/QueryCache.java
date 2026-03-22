package com.hibernate.practice.cache;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.hibernate.practice.entity.Alien;

public class QueryCache {

	public static void main(String[] args) {

		Configuration cfg = new Configuration().configure().addAnnotatedClass(Alien.class);

		SessionFactory sf = cfg.buildSessionFactory();

		Session session = sf.openSession();

		Transaction tx = session.beginTransaction();

		Session session1 = sf.openSession();
		session1.beginTransaction();
		Query query1 = session1.createQuery("from alien where aid=101");
		query1.setCacheable(true);
		Alien findAlien1 = (Alien) query1.uniqueResult();
		System.out.println(findAlien1);
		session1.close();

		Session session2 = sf.openSession();
		session2.beginTransaction();
		Query query2 = session2.createQuery("from alien where aid=101");
		query2.setCacheable(true);
		Alien findAlien2 = (Alien) query2.uniqueResult();
		System.out.println(findAlien2);
		session2.close();

		tx.commit();
	}

}

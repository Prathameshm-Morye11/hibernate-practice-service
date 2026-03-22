package com.hibernate.practice.cache;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.practice.entity.Alien;

public class FirstLevelCache {

	public static void main(String[] args) {

		Configuration cfg = new Configuration().configure().addAnnotatedClass(Alien.class);

		SessionFactory sf = cfg.buildSessionFactory();

		Session session = sf.openSession();

		Transaction tx = session.beginTransaction();

// 		Scenario 1. Calling two different ids . Getting 2 query and 2 output in same
// 		session

		Alien fetchAlien1 = session.get(Alien.class, 1);
		System.out.println(fetchAlien1);

		Alien fetchAlien2 = session.get(Alien.class, 2);
		System.out.println(fetchAlien2);

// 		Scenario 2. Calling two same ids. Getting 1 query and 2 output in same i.e
// 		from first level cache

//		Alien fetchAlien3 = session.get(Alien.class, 1);
//		System.out.println(fetchAlien3);

//		Alien fetchAlien4 = session.get(Alien.class, 1);
//		System.out.println(fetchAlien4);

// 		Scenario 3. Calling two same id with 2 different sessions. Getting 2 query and 2 output. because session is changed

//		Session session1 = sf.openSession();
//		Alien fetchAlien3 = session1.get(Alien.class, 1);
//		System.out.println(fetchAlien3);
//		session1.close();
//
//		Session session2 = sf.openSession();
//		Alien fetchAlien4 = session2.get(Alien.class, 1);
//		System.out.println(fetchAlien4);
//		session2.close();

		tx.commit();

	}
}

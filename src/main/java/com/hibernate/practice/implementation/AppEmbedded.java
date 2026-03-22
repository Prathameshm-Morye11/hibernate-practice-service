package com.hibernate.practice.implementation;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.practice.entity.AlienEmbedded;
import com.hibernate.practice.entity.EmbeddedName;

public class AppEmbedded {

	public static void main(String[] args) {

		AlienEmbedded alien = new AlienEmbedded();
		EmbeddedName eName = new EmbeddedName();
		eName.setFname("Prathamesh");
		eName.setMname("Prakash");
		eName.setLname("Morye");

		alien.setAid(101);
		alien.setAname(eName);
		alien.setColor("Grey");

		Configuration cfg = new Configuration().configure().addAnnotatedClass(AlienEmbedded.class);

		SessionFactory sf = cfg.buildSessionFactory();

		Session session = sf.openSession();

		Transaction tx = session.beginTransaction();

		session.persist(alien);

		tx.commit();
	}

}

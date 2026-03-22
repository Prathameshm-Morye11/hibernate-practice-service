package com.hibernate.practice.jpa.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaImplementation {

	public static void main(String[] args) {

		AlienJPA a = new AlienJPA();
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("my-persistence-unit");
		EntityManager em = emf.createEntityManager();
		AlienJPA alienDetails = em.find(AlienJPA.class, 1);
		System.out.println("Find Details" + alienDetails);
	}
}

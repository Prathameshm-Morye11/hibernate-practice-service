package com.hibernate.practice.cache.hibernate.query;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity(name = "Laptop")
public class Laptop {

	@Id
	private int lid;
	private String brand;
	private int price;
}

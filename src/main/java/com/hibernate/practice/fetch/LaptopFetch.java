package com.hibernate.practice.fetch;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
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
@Entity(name = "laptop_fetch")
public class LaptopFetch {

	@Id
	private int lid;
	private String brand;
	private int price;
	@ManyToOne
	private AlienFetch alienFetch;

}

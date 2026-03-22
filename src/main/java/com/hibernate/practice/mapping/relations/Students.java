package com.hibernate.practice.mapping.relations;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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
@Entity
public class Students {

	@Id
	private int rollno;
	private String name;
	private int marks;
	@OneToMany
	private List<Laptops> laptop = new ArrayList<>();

}

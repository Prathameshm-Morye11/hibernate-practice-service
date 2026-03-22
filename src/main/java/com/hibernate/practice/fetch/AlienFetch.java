package com.hibernate.practice.fetch;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
@Entity(name = "alien_fetch")
public class AlienFetch {

	@Id
	private int aid;
	private String aname;
	@OneToMany(mappedBy = "alienFetch", fetch = FetchType.EAGER)
	private List<LaptopFetch> laptopFetch = new ArrayList<>();
}

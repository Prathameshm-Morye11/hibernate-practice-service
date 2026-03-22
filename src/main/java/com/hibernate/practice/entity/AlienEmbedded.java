package com.hibernate.practice.entity;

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
@Entity(name = "alien_embedded_table")
public class AlienEmbedded {

	@Id
	private int aid;
	private EmbeddedName aname;
	private String color;

}

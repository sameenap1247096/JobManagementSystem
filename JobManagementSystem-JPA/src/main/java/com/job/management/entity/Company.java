package com.job.management.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor  // for JPA
public class Company {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	private String description;
	
	@JsonIgnore
	@OneToMany(mappedBy = "company") //relationship is controlled by the Job entity using the company field in Job entity.
	private List<Job> jobs;  // every comapny have a list of jobs
	
	
	@OneToMany(mappedBy = "company")
	private List<Review> reviews;
	
	public Company(Long id, String name, String description) {
		
		this.id = id;
		this.name = name;
		this.description = description;
	}

	
	
	
	
	
}

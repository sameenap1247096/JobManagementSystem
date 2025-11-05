package com.job.management.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Entity //tells spring that this class have to map to db
@Table(name = "job_table")
@Getter
@Setter
public class Job {
	
	@Id  // specify primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY)  // to manage primary key and to be created automatically
	private Long id;
	
	
	private String title;
	private String description;
	private String minSalary;
	private String maxSalary;
	private String location;
	
	@ManyToOne
	private Company company;
	
	public Job(Long id, String title, String description, String minSalary, String maxSalary, String location) {
		
		this.id = id;
		this.title = title;
		this.description = description;
		this.minSalary = minSalary;
		this.maxSalary = maxSalary;
		this.location = location;
	}

	
	

}

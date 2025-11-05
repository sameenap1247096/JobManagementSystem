package com.job.management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.job.management.entity.Job;
import com.job.management.implementation.JobImplementation;
import com.job.management.service.JobService;

@RestController
@RequestMapping("/jobs")
public class JobController {

	@Autowired // dependancy injection through field
	private JobService jobService;

	// the below is dependancy injection through constructor
	/*
	 * public JobController(JobService jobService) {
	 * 
	 * this.jobService = jobService; }
	 */

	@GetMapping()
	public ResponseEntity<List<Job>> fidAllJobs() {
		return ResponseEntity.ok(jobService.findAll());
	}

	@PostMapping()
	public ResponseEntity<String> addJobs(@RequestBody Job job) {
		jobService.createJob(job);
		return new ResponseEntity<>("Job added successfully", HttpStatus.OK);

	}

	@GetMapping("/{id}")
	public ResponseEntity<Job> findJobById(@PathVariable Long id) {
		Job job = jobService.findById(id);
		if (job == null)
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		return new ResponseEntity<>(job, HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteJob(@PathVariable Long id) {
		boolean delete= jobService.deleteJob(id);
		
		if(delete) {
			return new ResponseEntity<>("Job deleted successfully", HttpStatus.OK);
		}

		return new ResponseEntity<>("Job not deleted", HttpStatus.NOT_FOUND);

	}

	// @RequestMapping(value ="/{id}",method=RequestMethod.PUT)
	@PutMapping("/{id}")
	public ResponseEntity<String> updateJob(@PathVariable Long id, @RequestBody Job job) {
		boolean update=jobService.updateJob(job, id);

		if(update) {
			return new ResponseEntity<>("Job updated successfully", HttpStatus.OK);
		}
		return new ResponseEntity<>("Job not updated", HttpStatus.NOT_FOUND);
		

	}
}

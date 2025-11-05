package com.job.management.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job.management.entity.Job;
import com.job.management.repository.JobRepository;
import com.job.management.service.JobService;

@Service
public class JobImplementation implements JobService{

	private JobRepository jobRepository;
	
	public void JobRepository(JobRepository jobRepository) {
		this.jobRepository=jobRepository;
	}

	public List<Job> findAll() {
		return jobRepository.findAll();
	}

	public void createJob(Job job) {
		jobRepository.save(job);
		
	}

	public Job findById(Long id) {
		// TODO Auto-generated method stub

		Job jobs = jobRepository.findById(id).orElse(null);
		return jobs;
	}

	public boolean deleteJob(Long id) {

		try {
			jobRepository.deleteById(id);
			return true;
		} catch (Exception e) {
			return false;
		}
		
	}

	public boolean updateJob(Job job, Long id) {

		Optional<Job> jobOptional = jobRepository.findById(id);
		if(jobOptional.isPresent()) {
			Job item=jobOptional.get();
			item.setTitle(job.getTitle());
			item.setDescription(job.getDescription());
			item.setMinSalary(job.getMinSalary());
			item.setMaxSalary(job.getMaxSalary());
			item.setLocation(job.getLocation());
			jobRepository.save(item);
			return true;
		}
		
		return false;
	}

}

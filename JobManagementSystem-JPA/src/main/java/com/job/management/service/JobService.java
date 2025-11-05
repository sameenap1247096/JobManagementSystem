package com.job.management.service;

import java.util.List;

import com.job.management.entity.Job;

public interface JobService {
	List<Job> findAll();
	void createJob(Job job);
	Job findById(Long id);
	boolean deleteJob(Long id);
	boolean updateJob(Job job, Long id);

}

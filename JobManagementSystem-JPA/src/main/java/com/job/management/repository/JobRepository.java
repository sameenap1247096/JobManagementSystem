package com.job.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.job.management.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long>{

}

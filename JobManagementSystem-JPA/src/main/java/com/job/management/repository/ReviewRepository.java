package com.job.management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.job.management.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long>{

	//spring jpa will create the implementaion on this in runtime 
	List<Review> findByCompanyId(Long companyId);

}

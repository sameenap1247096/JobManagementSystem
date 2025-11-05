package com.job.management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.job.management.entity.Review;


public interface ReviewService {
	List<Review> findAllReview(Long Id);
	boolean addReview(Long id,Review review);
	Review findReviewById(Long companyId, Long reviewId);
	boolean deleteReview(Long companyId, Long reviewId);
	boolean updateReview(Long companyId, Long reviewId,Review review);
	
	
}

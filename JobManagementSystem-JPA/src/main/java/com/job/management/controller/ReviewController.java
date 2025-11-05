package com.job.management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.job.management.entity.Review;
import com.job.management.service.ReviewService;

@RestController
@RequestMapping("/company/{companyId}")
public class ReviewController {
	
	@Autowired
	private ReviewService reviewService;
	
	//get all review of a specific company
	@GetMapping("/reviews")
	public ResponseEntity<List<Review>> findAll(@PathVariable Long companyId) {
		return new ResponseEntity<>(reviewService.findAllReview(companyId), HttpStatus.OK);
	}
	
	// get review by review id of a specific company
	@GetMapping("/reviews/{reviewId}")
	public ResponseEntity<Review> findById(@PathVariable Long companyId,@PathVariable Long reviewId) {
		Review review = reviewService.findReviewById(companyId,reviewId);
		if(review !=null)
			return new ResponseEntity<>(review,HttpStatus.OK);
		
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@PostMapping("/reviews")
	public ResponseEntity<String> addReview(@PathVariable Long companyId, @RequestBody Review review) {
		boolean isAdded= reviewService.addReview(companyId, review);
		if(isAdded) {
			return new ResponseEntity<>("Review added successfully",HttpStatus.OK);
		}
		return new ResponseEntity<>("Review not added successfully",HttpStatus.NOT_FOUND);
	}
	
	//delete review by review id of a specific company
	@DeleteMapping("/review/{reviewId}")
	public ResponseEntity<String> deleteReview(@PathVariable Long companyId,@PathVariable Long reviewId) {
		boolean deleted = reviewService.deleteReview(companyId,reviewId);
		if(deleted) {
			return new ResponseEntity<>("Deleted",HttpStatus.OK);
		}
		return new ResponseEntity<>("Not found",HttpStatus.NOT_FOUND);
	}
	
	
	//update a review by review id of a specific company
	@PutMapping("/review/{reviewId}")
	public ResponseEntity<String> updateReview(@PathVariable Long companyId,@PathVariable Long reviewId, @RequestBody Review review) {
		boolean updated = reviewService.updateReview(companyId,reviewId,review);
		if(updated) {
			return new ResponseEntity<>("Updated",HttpStatus.OK);
		}
		return new ResponseEntity<>("Not found",HttpStatus.NOT_FOUND);
	}

}

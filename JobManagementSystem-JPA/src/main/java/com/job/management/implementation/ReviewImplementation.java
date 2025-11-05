package com.job.management.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job.management.entity.Company;
import com.job.management.entity.Review;
import com.job.management.repository.ReviewRepository;
import com.job.management.service.CompanyService;
import com.job.management.service.ReviewService;

@Service
public class ReviewImplementation implements ReviewService{
	
	@Autowired
	private ReviewRepository reviewRepository;
	
	@Autowired
	private CompanyService companyService;
	
	

	@Override
	public List<Review> findAllReview(Long companyId) { //find all reviews of a company
		List<Review> reviews = reviewRepository.findByCompanyId(companyId);		
		return reviews;
	}

	@Override
	public boolean addReview(Long companyId, Review review) {
		Company company = companyService.findCompanyById(companyId);
		
		if(company !=null) {
			review.setCompany(company);
			reviewRepository.save(review);
			return true;
		}
		
		return false;
		
	}

	@Override     // get review by review id of a specific company
	public Review findReviewById(Long companyId,Long reviewId) {
		List<Review> reviews = reviewRepository.findByCompanyId(companyId);
		return reviews.stream().filter(review -> review.getId().equals(reviewId))
				.findFirst().orElse(null);
	}

	@Override
	public boolean deleteReview(Long companyId, Long reviewId) {
		
		if(companyService.findCompanyById(companyId) !=null && reviewRepository.existsById(reviewId)) {
			Review review = reviewRepository.findById(reviewId).orElse(null);
			Company company = review.getCompany();
			company.getReviews().remove(review);
			review.setCompany(null);
			companyService.updateCompany(company, companyId);
			reviewRepository.deleteById(reviewId);
			return true;
			
		}
		else {
			return false;
		}
	}

	@Override
	public boolean updateReview(Long companyId,Long reviewId,Review updatedReview) {
		
		if(companyService.findCompanyById(companyId) !=null) {
			updatedReview.setCompany(companyService.findCompanyById(companyId));
			updatedReview.setId(reviewId);
			reviewRepository.deleteById(reviewId);
			reviewRepository.save(updatedReview);
			return true;
		}
		return false;	
	}
	

	

}

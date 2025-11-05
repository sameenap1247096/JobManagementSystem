package com.job.management.service;

import java.util.List;

import com.job.management.entity.Company;
import com.job.management.entity.Job;

public interface CompanyService {
	
	List<Company> findAllCompany();
	void createCompany(Company company);
	Company findCompanyById(Long id);
	boolean deleteCompany(Long id);
	boolean updateCompany(Company company, Long id);

}

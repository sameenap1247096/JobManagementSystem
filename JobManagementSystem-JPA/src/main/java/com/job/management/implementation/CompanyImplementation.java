package com.job.management.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.job.management.entity.Company;
import com.job.management.repository.CompanyRepository;
import com.job.management.service.CompanyService;

@Service
public class CompanyImplementation implements CompanyService{

	private CompanyRepository companyRepository;

	public CompanyImplementation(CompanyRepository companyRepository) {
		this.companyRepository = companyRepository;
	}

	public List<Company> findAllCompany() {
		List<Company> company = companyRepository.findAll();
		return company;
	}

	public Company findCompanyById(Long id) {
		Company company = companyRepository.findById(id).orElse(null);
		return company;
	}

	public void createCompany(Company company) {

		companyRepository.save(company);

	}

	public boolean deleteCompany(Long id) {
		try {
			companyRepository.deleteById(id);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public boolean updateCompany(Company company, Long id) {
		Optional<Company> optional = companyRepository.findById(id);
		if (optional.isPresent()) {
			Company itemCompany = optional.get();

			itemCompany.setName(company.getName());
			itemCompany.setDescription(company.getDescription());
			companyRepository.save(itemCompany);
			return true;
		}
		return false;
	}
}

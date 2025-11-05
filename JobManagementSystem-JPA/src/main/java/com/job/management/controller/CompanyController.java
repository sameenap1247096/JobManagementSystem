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

import com.job.management.entity.Company;
import com.job.management.implementation.CompanyImplementation;
import com.job.management.service.CompanyService;

@RestController
@RequestMapping("/company")
public class CompanyController {

	@Autowired
	private CompanyService companyService;

	@GetMapping()
	public ResponseEntity<List<Company>> findAllCompany() {
		return new ResponseEntity<>(companyService.findAllCompany(), HttpStatus.OK);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Company> findCompanyById(@PathVariable Long id) {

		Company company = companyService.findCompanyById(id);
		if (company == null)
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);

		return new ResponseEntity<>(company, HttpStatus.OK);
	}

	@PostMapping
	public ResponseEntity<String> createCompany(@RequestBody Company company) {
		companyService.createCompany(company);
		return new ResponseEntity<>("Company added successfully", HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCompany(@PathVariable Long id) {

		boolean delete = companyService.deleteCompany(id);
		if (delete)
			return new ResponseEntity<>("Comapny deleted", HttpStatus.OK);

		return new ResponseEntity<String>("Company not deleted", HttpStatus.NOT_FOUND);
	}

	@PutMapping("/{id}")
	public ResponseEntity<String> deleteCompany(@RequestBody Company company, @PathVariable Long id) {

		boolean update = companyService.updateCompany(company, id);
		if (update)
			return new ResponseEntity<>("Comapny updated", HttpStatus.OK);

		return new ResponseEntity<String>("Company not updated", HttpStatus.NOT_FOUND);
	}

}

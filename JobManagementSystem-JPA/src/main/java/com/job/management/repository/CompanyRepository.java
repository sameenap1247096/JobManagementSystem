package com.job.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.job.management.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long>{

}

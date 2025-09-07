package com.example.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Company;
import com.example.repository.CompanyRepository;
// import java.util.Optional;

@RestController
@RequestMapping("/companies")
public class CompanyController {
    private static final Logger logger = LoggerFactory.getLogger(CompanyController.class);
    
    @Autowired
    private CompanyRepository companyRepository;

    @GetMapping
    public List<Company> getAllCompanies() {
        logger.info("Fetching all companies");
        List<Company> companies = (List<Company>) companyRepository.findAll();
        logger.info("Found {} companies", companies.size());
        return companies;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable Integer id) {
        logger.info("Fetching company with ID: {}", id);
        return companyRepository.findById(id)
            .map(company -> {
                logger.info("Found company with ID: {}", id);
                return ResponseEntity.ok(company);
            })
            .orElseGet(() -> {
                logger.warn("Company with ID: {} not found", id);
                return ResponseEntity.notFound().build();
            });
    }

    @PostMapping
    public ResponseEntity<Company> createCompany(@RequestBody Company newCompany) {
        logger.info("Creating new company: {}", newCompany.getName());
        Company savedCompany = companyRepository.save(newCompany);
        logger.info("Created company with ID: {}", savedCompany.getCompany_ID());
        return ResponseEntity.ok(savedCompany);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Company> updateCompany(
            @PathVariable Integer id, 
            @RequestBody Company updatedCompany) {
        logger.info("Updating company with ID: {}", id);
        return companyRepository.findById(id)
            .map(existingCompany -> {
                logger.info("Found company with ID: {}, updating details", id);
                existingCompany.setName(updatedCompany.getName());
                existingCompany.setCompanyperson(updatedCompany.getCompanyperson());
                existingCompany.setJoboffered(updatedCompany.getJoboffered());
                Company savedCompany = companyRepository.save(existingCompany);
                logger.info("Company with ID: {} updated successfully", id);
                return ResponseEntity.ok(savedCompany);
            })
            .orElseGet(() -> {
                logger.warn("Company with ID: {} not found", id);
                return ResponseEntity.notFound().build();
            });
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Company> partiallyUpdateCompany(
            @PathVariable Integer id,
            @RequestBody Company partialUpdate) {
        logger.info("Partially updating company with ID: {}", id);
        return companyRepository.findById(id)
            .map(existingCompany -> {
                logger.info("Found company with ID: {}, applying partial update", id);
                if (partialUpdate.getName() != null) {
                    existingCompany.setName(partialUpdate.getName());
                }
                if (partialUpdate.getCompanyperson() != null) {
                    existingCompany.setCompanyperson(partialUpdate.getCompanyperson());
                }
                if (partialUpdate.getJoboffered() != null) {
                    existingCompany.setJoboffered(partialUpdate.getJoboffered());
                }
                Company savedCompany = companyRepository.save(existingCompany);
                logger.info("Company with ID: {} partially updated", id);
                return ResponseEntity.ok(savedCompany);
            })
            .orElseGet(() -> {
                logger.warn("Company with ID: {} not found", id);
                return ResponseEntity.notFound().build();
            });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable Integer id) {
        logger.info("Deleting company with ID: {}", id);
        if (companyRepository.existsById(id)) {
            companyRepository.deleteById(id);
            logger.info("Company with ID: {} deleted", id);
            return ResponseEntity.noContent().build();
        }
        logger.warn("Company with ID: {} not found", id);
        return ResponseEntity.notFound().build();
    }
}
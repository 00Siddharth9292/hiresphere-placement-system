package com.example.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.entity.Internship;
import com.example.repository.InternshipRepository;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/internships")
public class InternshipController {

    private static final Logger logger = LoggerFactory.getLogger(InternshipController.class);

    @Autowired
    private InternshipRepository internshipRepository;

    // Get all internships
    @GetMapping
    public ResponseEntity<List<Internship>> getAllInternships() {
        logger.info("Fetching all internships.");
        List<Internship> internships = (List<Internship>) internshipRepository.findAll();
        logger.info("Fetched {} internships.", internships.size());
        return ResponseEntity.ok(internships);
    }

    // Get internship by ID
    @GetMapping("/{internshipId}")
    public ResponseEntity<Internship> getInternshipById(@PathVariable("internshipId") String internshipId) {
        logger.info("Fetching internship with ID: {}", internshipId);
        Optional<Internship> internship = internshipRepository.findById(internshipId);

        if (internship.isPresent()) {
            logger.info("Internship found with ID: {}", internshipId);
            return ResponseEntity.ok(internship.get());
        } else {
            logger.warn("Internship with ID: {} not found.", internshipId);
            return ResponseEntity.notFound().build();
        }
    }

    // Create a new internship
    @PostMapping
    @Operation(summary = "Creates a new internship")
    public ResponseEntity<Internship> createInternship(@RequestBody Internship internship) {
        logger.info("Creating internship: {}", internship);
        Internship savedInternship = internshipRepository.save(internship);
        logger.info("Internship created with ID: {}", savedInternship.getId());
        return ResponseEntity.status(201).body(savedInternship);
    }

    // Delete internship by ID
    @DeleteMapping("/{internshipId}")
    @Operation(summary = "Deletes an internship by its ID")
    public ResponseEntity<String> deleteInternship(@PathVariable("internshipId") String internshipId) {
        logger.info("Attempting to delete internship with ID: {}", internshipId);
        Optional<Internship> internship = internshipRepository.findById(internshipId);

        if (internship.isPresent()) {
            internshipRepository.deleteById(internshipId);
            logger.info("Internship with ID: {} deleted successfully.", internshipId);
            return ResponseEntity.ok("Internship deleted successfully.");
        } else {
            logger.warn("Internship with ID: {} not found.", internshipId);
            return ResponseEntity.notFound().build();
        }
    }
}
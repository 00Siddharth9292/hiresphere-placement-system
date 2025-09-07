package com.example.controller;

import java.util.List;
import java.util.Optional;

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

import com.example.entity.Certification;
import com.example.repository.CertificationRepository;

@RestController
@RequestMapping("/certifications")
public class CertificationController {
    
    private static final Logger logger = LoggerFactory.getLogger(CertificationController.class);

    @Autowired
    private CertificationRepository certificationRepository;

    @GetMapping
    public List<Certification> getAllCertifications() {
        logger.info("Fetching all certifications from the repository.");
        List<Certification> certifications = (List<Certification>) certificationRepository.findAll();
        logger.info("Fetched {} certifications from the repository.", certifications.size());
        return certifications;
    }

    @GetMapping("/{certificationId}")
    public ResponseEntity<Certification> getCertificationById(@PathVariable String certificationId) {
        logger.info("Fetching certification with ID: {}", certificationId);
        Optional<Certification> optionalCertification = certificationRepository.findById(certificationId);
        
        if (optionalCertification.isPresent()) {
            logger.info("Found certification with ID: {}", certificationId);
            return ResponseEntity.ok(optionalCertification.get());
        } else {
            logger.warn("Certification with ID: {} not found.", certificationId);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Certification> createCertification(@RequestBody Certification newCertification) {
        logger.info("Creating a new certification with details: {}", newCertification);
        Certification savedCertification = certificationRepository.save(newCertification);
        logger.info("Certification created with ID: {}", savedCertification.getCertificationId());
        return ResponseEntity.ok(savedCertification);
    }

    @PutMapping("/{certificationId}")
    public ResponseEntity<Certification> updateCertification(
            @PathVariable String certificationId, 
            @RequestBody Certification updatedCertification) {
        logger.info("Updating certification with ID: {}", certificationId);
        Optional<Certification> optionalCertification = certificationRepository.findById(certificationId);

        if (optionalCertification.isPresent()) {
            Certification existingCertification = optionalCertification.get();
            logger.info("Found certification with ID: {}. Updating details.", certificationId);
            
            existingCertification.setStudentId(updatedCertification.getStudentId());
            existingCertification.setIssueDate(updatedCertification.getIssueDate());
            existingCertification.setStatus(updatedCertification.getStatus());
            
            certificationRepository.save(existingCertification);
            logger.info("Certification with ID: {} updated successfully.", certificationId);
            return ResponseEntity.ok(existingCertification);
        } else {
            logger.warn("Certification with ID: {} not found.", certificationId);
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{certificationId}")
    public ResponseEntity<Certification> patchCertification(
            @PathVariable String certificationId, 
            @RequestBody Certification partialUpdateCertification) {
        logger.info("Partially updating certification with ID: {}", certificationId);
        Optional<Certification> optionalCertification = certificationRepository.findById(certificationId);

        if (optionalCertification.isPresent()) {
            Certification existingCertification = optionalCertification.get();
            logger.info("Found certification with ID: {}. Applying partial update.", certificationId);
            
            if (partialUpdateCertification.getStudentId() != null) {
                existingCertification.setStudentId(partialUpdateCertification.getStudentId());
                logger.info("Updated student ID for certification with ID: {}", certificationId);
            }
            if (partialUpdateCertification.getIssueDate() != null) {
                existingCertification.setIssueDate(partialUpdateCertification.getIssueDate());
                logger.info("Updated issue date for certification with ID: {}", certificationId);
            }
            if (partialUpdateCertification.getStatus() != null) {
                existingCertification.setStatus(partialUpdateCertification.getStatus());
                logger.info("Updated status for certification with ID: {}", certificationId);
            }

            certificationRepository.save(existingCertification);
            logger.info("Certification with ID: {} partially updated successfully.", certificationId);
            return ResponseEntity.ok(existingCertification);
        } else {
            logger.warn("Certification with ID: {} not found.", certificationId);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{certificationId}")
    public ResponseEntity<Void> deleteCertification(@PathVariable String certificationId) {
        logger.info("Attempting to delete certification with ID: {}", certificationId);
        if (certificationRepository.existsById(certificationId)) {
            certificationRepository.deleteById(certificationId);
            logger.info("Certification with ID: {} deleted successfully.", certificationId);
            return ResponseEntity.noContent().build();
        }
        logger.warn("Certification with ID: {} not found for deletion.", certificationId);
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Certification>> getCertificationsByStudentId(@PathVariable String studentId) {
    logger.info("Fetching certifications for student ID: {}", studentId);
    List<Certification> certifications = certificationRepository.findByStudentId(studentId);
    
    if (certifications.isEmpty()) {
        logger.warn("No certifications found for student ID: {}", studentId);
        return ResponseEntity.noContent().build();
    }
    
    logger.info("Found {} certifications for student ID: {}", certifications.size(), studentId);
    return ResponseEntity.ok(certifications);
}
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Certification>> getCertificationsByStatus(@PathVariable String status) {
        logger.info("Fetching certifications with status: {}", status);
        List<Certification> certifications = certificationRepository.findByStatus(status);
        
        if (certifications.isEmpty()) {
            logger.warn("No certifications found with status: {}", status);
            return ResponseEntity.noContent().build();
        }
        
        logger.info("Found {} certifications with status: {}", certifications.size(), status);
        return ResponseEntity.ok(certifications);
    }
}
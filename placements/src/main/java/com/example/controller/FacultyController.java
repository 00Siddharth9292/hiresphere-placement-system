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

import com.example.entity.Faculty;
import com.example.repository.FacultyRepository;

@RestController
@RequestMapping("/faculties")
public class FacultyController {

    private static final Logger logger = LoggerFactory.getLogger(FacultyController.class);

    @Autowired
    private FacultyRepository facultyRepository;

    @GetMapping
    public List<Faculty> getAllFaculties() {
        logger.info("Fetching all faculty records.");
        List<Faculty> faculties = (List<Faculty>) facultyRepository.findAll();
        logger.info("Fetched {} faculty records.", faculties.size());
        return faculties;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Faculty> getFacultyById(@PathVariable("id") Long id) {
        logger.info("Fetching faculty with ID: {}", id);
        Optional<Faculty> facultyOpt = facultyRepository.findById(id);
        return facultyOpt.map(ResponseEntity::ok)
                         .orElseGet(() -> {
                             logger.warn("Faculty with ID: {} not found.", id);
                             return ResponseEntity.notFound().build();
                         });
    }

    @PostMapping
    public ResponseEntity<Faculty> createFaculty(@RequestBody Faculty newFaculty) {
        logger.info("Creating new faculty with details: {}", newFaculty);
        Faculty savedFaculty = facultyRepository.save(newFaculty);
        logger.info("Faculty created with ID: {}", savedFaculty.getT_id());
        return ResponseEntity.ok(savedFaculty);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Faculty> updateFaculty(@PathVariable("id") Long id, @RequestBody Faculty updatedFaculty) {
        logger.info("Updating faculty with ID: {}", id);
        Optional<Faculty> optionalFaculty = facultyRepository.findById(id);

        if (optionalFaculty.isPresent()) {
            Faculty existingFaculty = optionalFaculty.get();
            existingFaculty.setUsername(updatedFaculty.getUsername());
            existingFaculty.setName(updatedFaculty.getName());
            existingFaculty.setSubject(updatedFaculty.getSubject());
            existingFaculty.setEmail(updatedFaculty.getEmail());
            existingFaculty.setContact(updatedFaculty.getContact());
            existingFaculty.setPassword(updatedFaculty.getPassword());

            facultyRepository.save(existingFaculty);
            logger.info("Faculty with ID: {} updated successfully.", id);
            return ResponseEntity.ok(existingFaculty);
        } else {
            logger.warn("Faculty with ID: {} not found.", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Faculty> patchFaculty(@PathVariable("id") Long id, @RequestBody Faculty partialFaculty) {
        logger.info("Partially updating faculty with ID: {}", id);
        Optional<Faculty> optionalFaculty = facultyRepository.findById(id);

        if (optionalFaculty.isPresent()) {
            Faculty existingFaculty = optionalFaculty.get();

            if (partialFaculty.getUsername() != null) existingFaculty.setUsername(partialFaculty.getUsername());
            if (partialFaculty.getName() != null) existingFaculty.setName(partialFaculty.getName());
            if (partialFaculty.getSubject() != null) existingFaculty.setSubject(partialFaculty.getSubject());
            if (partialFaculty.getEmail() != null) existingFaculty.setEmail(partialFaculty.getEmail());
            if (partialFaculty.getContact() != null) existingFaculty.setContact(partialFaculty.getContact());
            if (partialFaculty.getPassword() != null) existingFaculty.setPassword(partialFaculty.getPassword());

            facultyRepository.save(existingFaculty);
            logger.info("Faculty with ID: {} partially updated.", id);
            return ResponseEntity.ok(existingFaculty);
        } else {
            logger.warn("Faculty with ID: {} not found.", id);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFaculty(@PathVariable("id") Long id) {
        logger.info("Deleting faculty with ID: {}", id);
        if (facultyRepository.existsById(id)) {
            facultyRepository.deleteById(id);
            logger.info("Faculty with ID: {} deleted successfully.", id);
            return ResponseEntity.ok().build();
        } else {
            logger.warn("Faculty with ID: {} not found.", id);
            return ResponseEntity.notFound().build();
        }
    }
}

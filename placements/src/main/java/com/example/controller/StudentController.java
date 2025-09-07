package com.example.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Student;
import com.example.repository.StudentRepository;


@RestController
@RequestMapping("/students")
public class StudentController {

    private static final Logger logger = LoggerFactory.getLogger(StudentController.class);

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping
    public List<Student> getAllStudents() {
        logger.info("Fetching all students from the repository.");
        List<Student> students = (List<Student>) studentRepository.findAll();
        logger.info("Fetched {} students from the repository.", students.size());
        return students;
    }

   
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student newStudent) {
        logger.info("Creating a new student with details: {}", newStudent);
        Student savedStudent = studentRepository.save(newStudent);
        logger.info("Student created with ID: {}", savedStudent.getId());
        return ResponseEntity.ok(savedStudent);
    }

 
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable("id") Long id, @RequestBody Student updatedStudent) {
        logger.info("Updating student with ID: {}", id);
        Optional<Student> optionalStudent = studentRepository.findById(id);

        if (optionalStudent.isPresent()) {
            Student existingStudent = optionalStudent.get();
            logger.info("Found student with ID: {}. Updating details.", id);
            existingStudent.setBatch(updatedStudent.getBatch());
            existingStudent.setCourse(updatedStudent.getCourse());
            studentRepository.save(existingStudent);
            logger.info("Student with ID: {} updated successfully.", id);
            return ResponseEntity.ok(existingStudent);
        } else {
            logger.warn("Student with ID: {} not found.", id);
            return ResponseEntity.notFound().build();
        }
    }

  
    @PatchMapping("/{id}")
    public ResponseEntity<Student> patchStudent(@PathVariable("id") Long id, @RequestBody Student partialUpdateStudent) {
        logger.info("Partially updating student with ID: {}", id);
        Optional<Student> optionalStudent = studentRepository.findById(id);

        if (optionalStudent.isPresent()) {
            Student existingStudent = optionalStudent.get();
            logger.info("Found student with ID: {}. Applying partial update.", id);
            
            if (partialUpdateStudent.getBatch() != null) {
                existingStudent.setBatch(partialUpdateStudent.getBatch());
                logger.info("Updated batch for student with ID: {}", id);
            }
            if (partialUpdateStudent.getCourse() != null) {
                existingStudent.setCourse(partialUpdateStudent.getCourse());
                logger.info("Updated course for student with ID: {}", id);
            }

            studentRepository.save(existingStudent);
            logger.info("Student with ID: {} partially updated successfully.", id);
            return ResponseEntity.ok(existingStudent);
        } else {
            logger.warn("Student with ID: {} not found.", id);
            return ResponseEntity.notFound().build();
        }
    }
}

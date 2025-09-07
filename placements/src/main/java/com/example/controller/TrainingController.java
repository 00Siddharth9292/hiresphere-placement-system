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

import com.example.entity.Training;
import com.example.repository.TrainingRepository;

@RestController
@RequestMapping("/trainings")
public class TrainingController {

    private static final Logger logger = LoggerFactory.getLogger(TrainingController.class);

    @Autowired
    private TrainingRepository trainingRepository;

    @GetMapping
    public List<Training> getAllTrainings() {
        logger.info("Fetching all trainings from the repository.");
        List<Training> trainings = (List<Training>) trainingRepository.findAll();
        logger.info("Fetched {} trainings from the repository.", trainings.size());
        return trainings;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Training> getTrainingById(@PathVariable Long id) {
        logger.info("Fetching training with ID: {}", id);
        Optional<Training> training = trainingRepository.findById(id);
        return training.map(ResponseEntity::ok)
                       .orElseGet(() -> {
                           logger.warn("Training with ID: {} not found.", id);
                           return ResponseEntity.notFound().build();
                       });
    }

    @PostMapping
    public ResponseEntity<Training> createTraining(@RequestBody Training newTraining) {
        logger.info("Creating a new training with details: {}", newTraining);
        Training savedTraining = trainingRepository.save(newTraining);
        logger.info("Training created with ID: {}", savedTraining.getTrainingId());
        return ResponseEntity.ok(savedTraining);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Training> updateTraining(@PathVariable Long id, @RequestBody Training updatedTraining) {
        logger.info("Updating training with ID: {}", id);
        Optional<Training> optionalTraining = trainingRepository.findById(id);

        if (optionalTraining.isPresent()) {
            Training existingTraining = optionalTraining.get();
            logger.info("Found training with ID: {}. Updating details.", id);
            
            existingTraining.setTrainingName(updatedTraining.getTrainingName());
            existingTraining.setDuration(updatedTraining.getDuration());
            existingTraining.setDifficultyLevel(updatedTraining.getDifficultyLevel());
            existingTraining.setTrainer(updatedTraining.getTrainer());
            
            Training savedTraining = trainingRepository.save(existingTraining);
            logger.info("Training with ID: {} updated successfully.", id);
            return ResponseEntity.ok(savedTraining);
        } else {
            logger.warn("Training with ID: {} not found.", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Training> patchTraining(@PathVariable Long id, @RequestBody Training partialUpdate) {
        logger.info("Partially updating training with ID: {}", id);
        Optional<Training> optionalTraining = trainingRepository.findById(id);

        if (optionalTraining.isPresent()) {
            Training existingTraining = optionalTraining.get();
            logger.info("Found training with ID: {}. Applying partial updates.", id);
            
            if (partialUpdate.getTrainingName() != null) {
                existingTraining.setTrainingName(partialUpdate.getTrainingName());
                logger.info("Updated training name for ID: {}", id);
            }
            if (partialUpdate.getDuration() != null) {
                existingTraining.setDuration(partialUpdate.getDuration());
                logger.info("Updated duration for ID: {}", id);
            }
            if (partialUpdate.getDifficultyLevel() != null) {
                existingTraining.setDifficultyLevel(partialUpdate.getDifficultyLevel());
                logger.info("Updated difficulty level for ID: {}", id);
            }
            if (partialUpdate.getTrainer() != null) {
                existingTraining.setTrainer(partialUpdate.getTrainer());
                logger.info("Updated trainer for ID: {}", id);
            }
            
            Training savedTraining = trainingRepository.save(existingTraining);
            logger.info("Training with ID: {} partially updated successfully.", id);
            return ResponseEntity.ok(savedTraining);
        } else {
            logger.warn("Training with ID: {} not found.", id);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTraining(@PathVariable Long id) {
        logger.info("Deleting training with ID: {}", id);
        if (trainingRepository.existsById(id)) {
            trainingRepository.deleteById(id);
            logger.info("Training with ID: {} deleted successfully.", id);
            return ResponseEntity.noContent().build();
        } else {
            logger.warn("Training with ID: {} not found.", id);
            return ResponseEntity.notFound().build();
        }
    }
}

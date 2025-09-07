package com.example.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Training;

@Repository
public interface TrainingRepository extends CrudRepository<Training, Long> {
    
}

package com.example.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Internship;

@Repository
public interface InternshipRepository extends CrudRepository<Internship , String>{
    
}
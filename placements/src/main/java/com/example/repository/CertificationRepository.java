package com.example.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Certification;

@Repository
public interface CertificationRepository extends CrudRepository<Certification , String>{
    List<Certification> findByStudentId(String studentId);
    List<Certification> findByStatus(String status);
}
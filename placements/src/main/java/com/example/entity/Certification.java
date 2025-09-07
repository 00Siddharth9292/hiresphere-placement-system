package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Certification {
    @Id
    private String certificationId;
    private String studentId;
    private String issueDate;
    private String status;
}
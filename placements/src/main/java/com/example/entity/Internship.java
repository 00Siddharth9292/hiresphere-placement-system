package com.example.entity;

import java.time.LocalDate;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "internship")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Internship {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "id", columnDefinition = "CHAR(36)", unique = true, nullable = false)
    private String id;

    @Column(name = "company_name", nullable = false)
    private String companyName;

    @Column(name = "intern_title", nullable = false)
    private String internTitle;

    @Column(name = "intern_description", columnDefinition = "TEXT")
    private String internDescription;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "is_paid")
    private boolean isPaid;

    @Column(name = "stipend")
    private double stipend;

    @Column(name = "location", nullable = false)
    private String location;
}
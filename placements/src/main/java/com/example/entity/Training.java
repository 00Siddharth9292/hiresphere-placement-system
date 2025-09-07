package com.example.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "training")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Training {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "training_id")
    private Long trainingId;

    @NotBlank
    @Size(max = 100)
    @Column(name = "training_name", nullable = false)
    private String trainingName;

    @Size(max = 50)
    @Column(name = "duration")
    private String duration;

    @Size(max = 20)
    @Column(name = "difficulty_level")
    private String difficultyLevel;

    @Size(max = 100)
    @Column(name = "trainer")
    private String trainer;
}
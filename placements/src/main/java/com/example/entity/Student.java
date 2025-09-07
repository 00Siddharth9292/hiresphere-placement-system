package com.example.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Long id;

    private String username;
    private Integer batch;
    private String course;
    private String name;
    private String email;
    private String contact;
    private String password;  // renamed from 'pass' to 'password' for consistency

    public Object getPassword() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public Object getId() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public Object getUsername() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}

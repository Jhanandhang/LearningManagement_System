package com.example.project.entity;

import jakarta.persistence.*;
import lombok.Data;



@Entity
@Table(name = "courses")
@Data
public class Course {

    @Id
    @Column(name = "idc")
    private Long id;

    @Column(name = "titlec", nullable = false)
    private String title;

    @Column(name = "description")
    private String description;

    @OneToOne
    @JoinColumn(name="studentId")
    private Enrollment enroll;
    
}

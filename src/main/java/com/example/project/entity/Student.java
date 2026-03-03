package com.example.project.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "students")
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "studentId")
    private int studentId;

    @Column(name = "studentName")
    private String studentName; 

    @Column(name = "studentEmail")
    private String studentEmail; 

    
}

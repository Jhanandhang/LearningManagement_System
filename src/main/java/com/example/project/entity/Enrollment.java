package com.example.project.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "enrollments")
@Data
public class Enrollment  {
    @Id
    @Column(name = "studentId")
    private int studentId;

    @Column(name = "enrollmentdate")
    private String enrollmentDate;
    
}

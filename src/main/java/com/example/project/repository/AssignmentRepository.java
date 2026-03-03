package com.example.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.project.entity.Assignment;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {}

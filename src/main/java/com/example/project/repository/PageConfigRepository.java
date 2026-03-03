package com.example.project.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.project.entity.PaginationConfig;


@Repository
public interface PageConfigRepository extends JpaRepository<PaginationConfig,Integer> {

	List<PaginationConfig> findByEmpNameStartingWith(String sortBy);

	List<PaginationConfig> findByEmpNameEndingWith(String sortBy);

	List<PaginationConfig> findByEmpNameContains(String sortBy);

	List<PaginationConfig> findByEmpNameContaining(String sortBy);

	List<PaginationConfig> findByEmpNameNotContaining(String sortBy);

	
}

package com.example.project.service;

import com.example.project.entity.Assignment;
import com.example.project.entity.PaginationConfig;
import com.example.project.repository.AssignmentRepository;
import com.example.project.repository.PageConfigRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.mail.javamail.JavaMailSender;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AssignmentService {
	
	@Autowired
	JavaMailSender sender;
	
	@Autowired
	AssignmentRepository assingmentRepository;
	
	@Autowired
	PageConfigRepository pgcrepository;

    public AssignmentService(AssignmentRepository assignmentRepository) {
        this.assingmentRepository = assignmentRepository;
    }

    public List<Assignment> getAllAssignments() {
        return assingmentRepository.findAll();
    }

    public Assignment getAssignmentById(Long id) {
        return assingmentRepository.findById(id).orElse(null);
    }

    public Assignment createAssignment(Assignment assignment) {
        return assingmentRepository.save(assignment);
    }

    public Assignment updateAssignment(Long id, Assignment updatedAssignment) {
        Optional<Assignment> existingAssignment = assingmentRepository.findById(id);
        if (existingAssignment.isPresent()) {
            updatedAssignment.setId(id);
            return assingmentRepository.save(updatedAssignment);
        }
        return null;
    }

    public void deleteAssignment(Long id) {
        assingmentRepository.deleteById(id);
    }
    public List<PaginationConfig> fetchDetailsOfPage(int paginationid, int pagesize, String SortBy) {
		Pageable page = PageRequest.of(paginationid, pagesize, Sort.by(SortBy).ascending());
		return pgcrepository.findAll(page).getContent();
		
	}

	public List<PaginationConfig> startQuery(String sortBy) {
		return pgcrepository.findByEmpNameStartingWith(sortBy);
	}

	public List<PaginationConfig> endQuery(String sortBy) {
		return pgcrepository.findByEmpNameEndingWith(sortBy);
	}

	public List<PaginationConfig> Contains(String sortBy) {
		return pgcrepository.findByEmpNameContains(sortBy);
	}

	public List<PaginationConfig> containQuery(String sortBy) {
		return pgcrepository.findByEmpNameContaining(sortBy);
	}

	public List<PaginationConfig> notContaining(String sortBy) {
		return pgcrepository.findByEmpNameNotContaining(sortBy);
	}
		


    

}

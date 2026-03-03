package com.example.project.controller;

import com.example.project.entity.Assignment;
import com.example.project.entity.PaginationConfig;
import com.example.project.service.AssignmentService;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assignments")
public class AssignmentController {
    private final AssignmentService assignmentService;
    
    

    public AssignmentController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    @GetMapping
    public List<Assignment> getAllAssignments() {
        return assignmentService.getAllAssignments();
    }

    @GetMapping("/{id}")
    public Assignment getAssignmentById(@PathVariable Long id) {
        return assignmentService.getAssignmentById(id);
    }

    @PostMapping("/assignment")
    public Assignment createAssignment(@RequestBody Assignment assignment) {
        return assignmentService.createAssignment(assignment);
    }

    @PutMapping("/{id}")
    public Assignment updateAssignment(@PathVariable Long id, @RequestBody Assignment assignment) {
        return assignmentService.updateAssignment(id, assignment);
    }

    @DeleteMapping("/{id}")
    public void deleteAssignment(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
    }
    @GetMapping("/start")
	public List<PaginationConfig> startQuery(@RequestParam String sortBy){
		return assignmentService.startQuery(sortBy);
	}
	
	@GetMapping("/end")
	public List<PaginationConfig> endQuery(@RequestParam String sortBy){
		return assignmentService.endQuery(sortBy);	
	}
	
	@GetMapping("/contains")
    public List<PaginationConfig> Contains(@RequestParam String sortBy) {
        return assignmentService.Contains(sortBy);
    }
	
	@GetMapping("/containing")
	public List<PaginationConfig> containQuery(@RequestParam String sortBy){
		return assignmentService.containQuery(sortBy);	
	}
	
	@GetMapping("/notcontaining")
    public List<PaginationConfig> notContaining(@RequestParam String sortBy) {
        return assignmentService.notContaining(sortBy);
    }
	@GetMapping("/pagination")
	public List<PaginationConfig> fetchPaginationDetails(@RequestParam int paginationid, @RequestParam int pagesize, @RequestParam String SortBy){
		return assignmentService.fetchDetailsOfPage(paginationid, pagesize, SortBy);
		
	}


    
   
    
    
}                                  

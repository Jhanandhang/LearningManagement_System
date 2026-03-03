package com.example.project.controller;
import com.example.project.entity.Instructor;
import com.example.project.service.InstructorService;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {
    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public List<Instructor> getAllInstructors() {
        return instructorService.getAllInstructors();
    }

    

    @PostMapping
    public Instructor createInstructor(@RequestBody Instructor instructor) {
        return instructorService.createInstructor(instructor);
    }
   
   

  
    @PostMapping("/assignment")
    public Instructor stuData(@RequestParam Instructor data) {
    	return instructorService.assign(data);
    }
    
    
}

package com.example.project.controller;

import com.example.project.entity.Enrollment;
import com.example.project.service.EnrollmentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollementController {
	@Autowired
    EnrollmentService enrollmentService;

    public EnrollementController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public List<Enrollment> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }

    @GetMapping("/{id}")
    public Enrollment getEnrollmentById(@PathVariable int id) {
        return enrollmentService.getEnrollmentById(id);
    }

    @PostMapping
    public Enrollment createEnrollment(@RequestBody Enrollment enrollment) {
        return enrollmentService.createEnrollment(enrollment);
    }

//    @PutMapping("/{id}")
//    public Enrollment updateEnrollment(@PathVariable int id, @RequestBody Enrollment enrollment) {
//        return enrollmentService.updateEnrollment(id, enrollment);
//    }

    @DeleteMapping("/{id}")
    public void deleteEnrollment(@PathVariable int id) {
        enrollmentService.deleteEnrollment(id);
    }
    @PostMapping("/smtp")
	public String mailData(@RequestParam String receiver, @RequestParam String subject, @RequestParam String body) {
		return enrollmentService.mailConfigData(receiver, subject, body);
	}


  
}

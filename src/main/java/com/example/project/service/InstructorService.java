package com.example.project.service;


import com.example.project.entity.Instructor;
import com.example.project.repository.InstructorRepository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {
	@Autowired
    InstructorRepository instructorRepository;@Autowired
	JavaMailSender sender;
	
	
	

    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }

   
    public Instructor createInstructor(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    

   

	public Instructor assign(Instructor data) {
		 return instructorRepository.save(data);
	}

	}

    

	


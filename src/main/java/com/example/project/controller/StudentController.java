package com.example.project.controller;



import com.example.project.entity.Student;

import com.example.project.service.StudentService;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentService studentService;
  
   
    @GetMapping("/fetchstudetails")
	 public List<Student> fetchStuDetails() {
		 return studentService.fetchStudentDetails();
	 }
	 @PostMapping("/insertstudata")
	 public  Student insertStuData(@RequestBody Student data){
		 return studentService.insertStudentData(data);
	 }
	 @DeleteMapping("/deleterecordbysbyid/{stuid}")
	 public String  deleteStuData(@PathVariable int studentid){
		 return  studentService.deleteData(studentid);
	 }
	 @PutMapping("/updateData/{stuid}")
	 public String updateExistingData(@PathVariable int studentid,@RequestBody Student data) {
		 return studentService.updateData(studentid,data);
	 }
	 

	

	  

	   
}

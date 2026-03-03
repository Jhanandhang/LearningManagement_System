package com.example.project.service;



import com.example.project.entity.Student;
import com.example.project.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    
    @Autowired
    StudentRepository repo;
    public List<Student> fetchStudentDetails(){
   	 return repo.findAll();
    }

    public Student insertStudentData(Student data) {
   		 return repo.save(data);
    }
    public String  deleteData(int studentId){
   	 if(repo.existsById(studentId)) {
   		 repo.deleteById(studentId);
   		 return "Data deleted successfully";
   	 }
   	 else {
   		 return studentId+"Data not found";
   	 }
    }
    public String updateData(int studentId,Student data){
   	 if(repo.existsById(studentId)) {
   		 repo.save(data);
   		 return studentId+" Data updated Successfully";
   	 }
   	 else {
   		 return studentId+" Data not found";
   	 }
    }

	public  Student stuData(Student data) {
		return repo.save(data);
	}


    public Student saveStudent(Student student) {
        return repo.save(student);
    }

	
}

	

	

	

	
    
   



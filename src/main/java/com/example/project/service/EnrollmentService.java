package com.example.project.service;

import com.example.project.entity.Email;
import com.example.project.entity.Enrollment;
import com.example.project.repository.EnrollementRepository;
import com.example.project.repository.SmtpEmailServiceConfigRepository;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {
	@Autowired
     EnrollementRepository enrollmentRepository;
    @Autowired
    JavaMailSender mail;
    @Autowired
    SmtpEmailServiceConfigRepository smtprepo;
    public EnrollmentService(EnrollementRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Enrollment getEnrollmentById(int id) {
        return enrollmentRepository.findById(id).orElse(null);
    }

    public Enrollment createEnrollment(Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }

//    public Enrollment updateEnrollment(int id, Enrollment updatedEnrollment) {
//        Optional<Enrollment> existingEnrollment = enrollmentRepository.findById(id);
//        if (existingEnrollment.isPresent()) {
//            updatedEnrollment.setId(id);
//            return enrollmentRepository.save(updatedEnrollment);
//        }
//        return null;
//    }

    public void deleteEnrollment(int id) {
        enrollmentRepository.deleteById(id);
    }
    public String mailConfigData(String receiver, String subject, String body) {
        MimeMessage msg = mail.createMimeMessage();
		
		  MimeMessageHelper help = new MimeMessageHelper(msg);
		
		try {
			help.setTo(receiver);
			help.setSubject(subject);
			help.setText(body);
			
			mail.send(msg);
			
			Email sentity = new Email();
			
			sentity.setReceiver(receiver);
			sentity.setSubject(subject);
			sentity.setContent(body);		
			
			smtprepo.save(sentity);
			
			return "Mail Sent Successfully";
			
		} catch (MessagingException e) {
			return "Message Failed";
		}
		
	}



   

}

package com.example.project.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.project.entity.Email;


@Repository
public interface SmtpEmailServiceConfigRepository extends JpaRepository<Email,Integer> {

}

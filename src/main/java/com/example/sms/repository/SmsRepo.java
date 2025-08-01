package com.example.sms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sms.entity.Sms;

@Repository
public interface SmsRepo extends JpaRepository<Sms, Integer > {

	List<Sms> findByStudentId(int studentId);

}

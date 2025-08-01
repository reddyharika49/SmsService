package com.example.sms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sms.entity.Sms;
import com.example.sms.repository.SmsRepo;

@Service
public class SmsService {
	@Autowired
	private SmsRepo repoObj;

	public Sms addSms(Sms sms) {
		// TODO Auto-generated method stub
		return repoObj.save(sms);
	}

	public List<Sms> getSmsByStudentId(int studentId) {
		// TODO Auto-generated method stub
		return repoObj.findByStudentId(studentId);
	}
}

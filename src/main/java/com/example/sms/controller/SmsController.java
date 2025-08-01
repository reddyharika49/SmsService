package com.example.sms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.sms.entity.Sms;
import com.example.sms.service.SmsService;

@RestController
public class SmsController {
   @Autowired
   private SmsService serviceObj;
   
   @PostMapping("/sms/{sms}")
   public Sms addSms(@RequestBody Sms sms) {
	   return serviceObj.addSms(sms);
   }
   
   @GetMapping("/sms/{studentId}")
   public List<Sms> getSmsByStudentId(@PathVariable int studentId)
   {
	   return serviceObj.getSmsByStudentId(studentId);
   }
}

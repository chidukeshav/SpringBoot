package com.jsp.SpringBootCRUD.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;


@Service
public class EmailService {

	@Autowired
	JavaMailSender sender;
	

	public String sendEmail(String setTo,  String otp) {
		//String otp=generator.generateOtp();
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom("chidukeshav@gmail.com");
		message.setTo(setTo);
		message.setSubject("Sending otp");
		message.setText("The otp id:"+" "+otp);
		sender.send(message);
		return "mail sent successfully";

	}
	





}
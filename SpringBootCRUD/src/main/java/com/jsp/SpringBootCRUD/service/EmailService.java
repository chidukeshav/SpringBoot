package com.jsp.SpringBootCRUD.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.jsp.SpringBootCRUD.util.OtpGenerator;

@Service
public class EmailService {

	@Autowired
	JavaMailSender sender;
	@Autowired
	OtpGenerator generator;

	public String sendEmail(String setTo, String subject, String text) {
		String otp=generator.generateOtp();
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom("chidukeshav@gmail.com");
		message.setTo(setTo);
		message.setSubject(subject);
		message.setText(text+" "+otp);
		sender.send(message);
		return "mail sent successfully";

	}
	





}
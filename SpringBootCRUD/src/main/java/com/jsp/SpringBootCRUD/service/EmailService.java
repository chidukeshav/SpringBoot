package com.jsp.SpringBootCRUD.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	@Autowired
	JavaMailSender sender;

	public String sendEmail(String setTo, String subject, String text) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom("chidukeshav@gmail.com");
		message.setTo(setTo);
		message.setSubject(subject);
		message.setText(text);
		sender.send(message);
		return "mail sent successfully";

	}
}
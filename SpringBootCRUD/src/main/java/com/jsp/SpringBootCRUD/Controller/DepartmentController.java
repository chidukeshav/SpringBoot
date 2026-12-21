package com.jsp.SpringBootCRUD.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.SpringBootCRUD.entity.Depertment;
import com.jsp.SpringBootCRUD.entity.Student;
import com.jsp.SpringBootCRUD.service.DepartmentService;
import com.jsp.SpringBootCRUD.service.EmailService;
import com.jsp.SpringBootCRUD.util.OtpGenerator;

@RestController
@RequestMapping("/department")
public class DepartmentController {

	@Autowired
	DepartmentService departmentService;

	@Autowired
	EmailService emailService;

	@Autowired
	OtpGenerator generator;

	@PostMapping("/save")
	public Depertment saveDepartment(@RequestBody Depertment d) {
		for (Student s : d.getStudentlist()) {
			String otp = generator.generateOtp();
			s.setOtp(otp);
			emailService.sendEmail(s.getEmail(), otp);
			s.setDepertment(d);
		}
		return departmentService.saveDepertment(d);
	}
}

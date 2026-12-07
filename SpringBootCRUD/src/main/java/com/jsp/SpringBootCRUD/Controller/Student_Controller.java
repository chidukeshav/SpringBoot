package com.jsp.SpringBootCRUD.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.SpringBootCRUD.entity.Student;
import com.jsp.SpringBootCRUD.service.Student_service;

@RestController
public class Student_Controller {

	@Autowired
	Student_service service;

	@PostMapping("/save")
	public Student save(@RequestBody Student s) {
		return service.saveStudent(s);
	}
}
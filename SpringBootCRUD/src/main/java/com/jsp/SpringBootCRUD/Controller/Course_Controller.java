package com.jsp.SpringBootCRUD.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.SpringBootCRUD.entity.Course;
import com.jsp.SpringBootCRUD.service.Course_Service;

@RestController
@RequestMapping("/course")
public class Course_Controller {
	@Autowired
	Course_Service course_Service;

	@PostMapping("/save")
	public Course save(@RequestBody Course course) {
		return course_Service.save(course);

	}

	@PostMapping("/saveAll")
	public List<Course> saveAll(@RequestBody List<Course> courses) {
		return course_Service.saveAll(courses);
	}
}

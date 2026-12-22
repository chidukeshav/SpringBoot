package com.jsp.SpringBootCRUD.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.SpringBootCRUD.entity.Course;
import com.jsp.SpringBootCRUD.entity.Student;
import com.jsp.SpringBootCRUD.repo.Course_repo;
import com.jsp.SpringBootCRUD.repo.Student_repo;



@Service
public class Course_Service {
	
	@Autowired
	Course_repo course_repo;
	@Autowired
	Student_repo repo;
	
	public Course save(Course course) {
		return course_repo.save(course);
	}
	
	public List<Course> saveAll(List<Course> courses){
		return course_repo.saveAll(courses);
	}
	public List<Student> saveStudent(List<Student> ls){
		return repo.saveAll(ls);
	}
	
}
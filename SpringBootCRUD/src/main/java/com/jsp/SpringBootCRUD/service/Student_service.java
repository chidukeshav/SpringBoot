package com.jsp.SpringBootCRUD.service;





import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.SpringBootCRUD.entity.Student;
import com.jsp.SpringBootCRUD.repo.Student_repo;

@Service
public class Student_service {
	
	@Autowired
	Student_repo repo;
	
	

	public Student saveStudent(Student s) {
		return repo.save(s);
	}



	
}
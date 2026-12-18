package com.jsp.SpringBootCRUD.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.SpringBootCRUD.entity.Depertment;
import com.jsp.SpringBootCRUD.repo.DepartmentRepo;

@Service
public class DepartmentService {
	@Autowired
	DepartmentRepo departmentRepo;

	public Depertment saveDepertment(Depertment d) {
		return departmentRepo.save(d);
	}
}

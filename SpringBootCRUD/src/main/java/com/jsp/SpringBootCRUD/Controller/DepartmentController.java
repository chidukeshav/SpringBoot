package com.jsp.SpringBootCRUD.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.SpringBootCRUD.entity.Depertment;
import com.jsp.SpringBootCRUD.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {

	@Autowired
	DepartmentService departmentService;

	@PostMapping("/save")
	public Depertment saveDepertment(@RequestBody Depertment d) {
		return departmentService.saveDepertment(d);
	}
}

package com.jsp.SpringbootCRUDOperation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.SpringbootCRUDOperation.entity.Student;
import com.jsp.SpringbootCRUDOperation.service.StudentService;

@RestController
public class StudentController {
	@Autowired
	StudentService ss;
	
	@PostMapping("/save")
	public Student save(Student s) {
		return ss.saveStudent(s);
	}
	
	@GetMapping("/findall")
	public List<Student> findAll(){
		return ss.findAllStudent1();
		
	}
	@PostMapping("/saveall")
	public List<Student> saveaAllStudents(@RequestBody List<Student> se){
		return ss.saveAll(se);
		
		
		
	}
	@PutMapping("/update")
	public Student Update(Student s) {
		return ss.update(s);
	}
	
	@GetMapping("/findbyid/{id}")
	public Student findbyid(@PathVariable int id) {
		return ss.findById(id);
	}
	
	@PatchMapping("/patchupdate/{id}")
	public Student partial(@PathVariable int id,@RequestBody Student data) {
		return ss.partialUpdate(id, data);
	}
	
	@DeleteMapping("/delbyid/{id}")
	public void delbyid(@PathVariable int id) {
		ss.delete(id);
	}
	
	@DeleteMapping("/del/{id}")
	public void del(@PathVariable int id) {
		ss.delete(id);
	}
	
	@DeleteMapping("/del")
	public void del() {
		ss.deteleall();
	}
	
}

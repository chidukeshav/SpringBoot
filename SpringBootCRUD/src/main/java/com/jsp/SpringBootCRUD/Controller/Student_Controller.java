package com.jsp.SpringBootCRUD.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.SpringBootCRUD.entity.Student;
import com.jsp.SpringBootCRUD.service.EmailService;
import com.jsp.SpringBootCRUD.service.Student_service;

@RestController
public class Student_Controller {

	@Autowired
	Student_service service;
	
	@Autowired
	EmailService eservice;
	

	@PostMapping("/save/{dname}")
	public Student save(@PathVariable String dname,@RequestBody Student s) {
		return service.saveStudent(dname,s);
	}

	@PostMapping("/saveAll")
	public List<Student> saveAll(@RequestBody List<Student> s) {
		return service.saveAllStudent(s);
	}

	@GetMapping("/findAll")
	public List<Student> findAlls() {
		return service.findAllStudent();
	}

	@GetMapping("/find/{id}")
	public Student findbyId(@PathVariable int id) {
		return service.findById(id);

	}

	@GetMapping("/findall")
	public List<Student> findAll() {
		return service.findAll();
	}

	@PutMapping("/update")
	public Student update(@RequestBody Student s) {
		return service.update(s);
	}

	@PatchMapping("/partial/{id}")
	public Student updateCompletely(@PathVariable int id, @RequestBody Student s) {
		return service.partiallyUpdate(id, s);

	}

	@DeleteMapping("/deleteById/{id}")
	public void deleteById(@PathVariable int id) {
		service.deleteById(id);
	}

	@DeleteMapping("/delete/{id}")
	public void delete(@PathVariable int id) {
		service.delete(id);
	}

	@DeleteMapping("/deleteall")
	public void deleteAll() {
		service.deleteAll();
	}

	@GetMapping("/findname/{name}")
	public List<Student> findByName(@PathVariable String name) {
		return service.finalByName(name);
	}

	@GetMapping("/marks/{min}/{max}")
	public List<Student> findByMarks(@PathVariable double min, @PathVariable double max) {
		return service.findBymarks(min, max);
	}

	@GetMapping("/find/{name}/{marks}")
	public List<Student> findByNameAndMarks(@PathVariable String name, @PathVariable double marks) {
		return service.findByNameAndmarksgreaterThan(name, marks);
	}
	
	
	@GetMapping("/verify/{id}/{otp}")
	public String verify(int id, String otp) {
		return service.verify(id, otp);
	}
	
//	@GetMapping("/email/{setTo}/{subject}/{text}")
//	public String sendMail(@PathVariable String setTo,@PathVariable String subject,@PathVariable String text) {
//		return eservice.sendEmail(setTo, subject, text);
//	}
	@PostMapping("/assign/{sid}/{cid}")
	public Student assigncourse(@PathVariable int sid,@PathVariable  List<Integer>cid) {
		return service.assigncourse(sid, cid);
	}
	
	@GetMapping("/get/{pagenum}/{size}")
	public Page<Student>getStudent(@PathVariable int pagenum,@PathVariable int size){
		return service.findwithpagination(pagenum, size);
	}
}
package com.jsp.SpringBootCRUD.service;

import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.jsp.SpringBootCRUD.entity.Course;
import com.jsp.SpringBootCRUD.entity.Depertment;
import com.jsp.SpringBootCRUD.entity.Student;
import com.jsp.SpringBootCRUD.exception.StudentNotFound;
import com.jsp.SpringBootCRUD.repo.Course_repo;
import com.jsp.SpringBootCRUD.repo.DepartmentRepo;
import com.jsp.SpringBootCRUD.repo.Student_repo;
import com.jsp.SpringBootCRUD.util.OtpGenerator;

@Service
public class Student_service {

	@Autowired
	Student_repo repo;

	@Autowired
	OtpGenerator generator;
	@Autowired
	EmailService emailservice;

	@Autowired
	DepartmentRepo departmentRepo;
	
	@Autowired
	Course_repo course_repo;

	public Student saveStudent( String dname,Student student) {
		String otp = generator.generateOtp();

		student.setOtp(otp);
		if (repo.existsByEmail(student.getEmail())) {
			throw new RuntimeException("Student Already exist");

		}

		Depertment depertment = departmentRepo.findByDname(dname)
				.orElseThrow(() -> new RuntimeException("Dept not found"));
		student.setDepertment(depertment);

		if (student.getAddress() != null) {
			student.getAddress().setStudent(student);
		}
		Student s = repo.save(student);
		emailservice.sendEmail(s.getEmail(), otp);
		return s;
	}

	public String verify(int id, String otp) {
		Student s = findById(id);
		if (s.getOtp() != null && s.getOtp().equals(otp)) {
			s.setOtp("verified");
			repo.save(s);
			return "verified Successfully";
		}
		return "not verified";

	}

//	public Student saveStudent(Student s) {
//		return repo.save(s);
//	}

	public List<Student> saveAllStudent(List<Student> s) {
		return repo.saveAll(s);

	}

	public List<Student> findAllStudent() {
		return repo.findAll();

	}

	public Student findById(int id) {
		Optional<Student> s = repo.findById(id);
		if (s.isPresent()) {
			return s.get();
		}
		throw new StudentNotFound();

	}

	public List<Student> findAll() {
		return repo.findAll();
	}

	public Student update(Student s) {
		return repo.save(s);
	}

	public Student partiallyUpdate(int id, Student editedData) {
		Student existing = findById(id);
		existing.setAge(editedData.getAge());
		existing.setMarks(editedData.getMarks());
		return repo.save(existing);
	}

	public void deleteById(int id) {
		repo.findById(id);
	}

	public void delete(int id) {
		Student s = findById(id);
		repo.delete(s);
	}

	public void deleteAll() {
		repo.deleteAll();
	}

	public List<Student> finalByName(String name) {
		return repo.findByName(name);
	}

	public List<Student> findBymarks(double min, double max) {
		return repo.findByMarksBetween(min, max);

	}

	// custom querry
	public List<Student> findByNameAndmarksgreaterThan(String name, double marks) {
		return repo.findByNameAndMarksGreaterthan(name, marks);
	}
	
	public Student assigncourse(int sid, List<Integer>cid) {
		Student s= findById(sid);
		List<Course>courses=course_repo.findAllById(cid);
		s.setCourses(courses);
		return repo.save(s);
	}
	public Page<Student>findwithpagination(int pagenum,int size){
		Pageable pageable=PageRequest.of(pagenum, size);
		return repo.findAll(pageable);
		
	}

}




package com.jsp.SpringbootCRUDOperation.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.SpringbootCRUDOperation.entity.Student;
import com.jsp.SpringbootCRUDOperation.repository.Studentrepo;

@Service
public class StudentService {
	@Autowired
	Studentrepo sr;

	public Student saveStudent(Student s) {
		return sr.save(s);
	}

	public List<Student> saveAll(List<Student> s) {
		return sr.saveAll(s);
	}

	public List<Student> findAllStudent1() {
		return sr.findAll();
	}

	public Student findById(int id) {
		Optional<Student> s = sr.findById(id);
		if (s.isPresent()) {
			return s.get();
		}
		return null;
	}

	public Student update(Student s) {
		return sr.save(s);
	}

	
	
	public Student partialUpdate(int id, Student editData) {
		Student exist = findById(id);
		exist.setName(editData.getName());
		return sr.save(exist);
	}

	public void deleteById(int id) {
		sr.findById(id);
		System.out.println("successfully deleted  the data of id "+id);
	}

	public void delete(int id) {
		Student s = findById(id);
		sr.delete(s);
		System.out.println("successfully deleted  the data of id "+id);
	}

	public void deteleall() {
		sr.deleteAll();
		System.out.println("successfully deleted all the data");
	}

}

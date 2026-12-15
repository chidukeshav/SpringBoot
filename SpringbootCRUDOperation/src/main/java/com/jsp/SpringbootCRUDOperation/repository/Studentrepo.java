package com.jsp.SpringbootCRUDOperation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.SpringbootCRUDOperation.entity.Student;

public interface Studentrepo extends JpaRepository<Student, Integer> {
	

}

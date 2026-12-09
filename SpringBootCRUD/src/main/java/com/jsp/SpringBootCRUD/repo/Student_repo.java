package com.jsp.SpringBootCRUD.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.SpringBootCRUD.entity.Student;

public interface Student_repo extends JpaRepository<Student, Integer> {

	List<Student> findByName(String name);

	List<Student> findByMarksBetween(double min, double max);

	List<Student> findByMarksGreaterThan(double marks);

}
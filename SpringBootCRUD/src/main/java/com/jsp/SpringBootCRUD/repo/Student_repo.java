package com.jsp.SpringBootCRUD.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jsp.SpringBootCRUD.entity.Student;

public interface Student_repo extends JpaRepository<Student, Integer> {

	List<Student> findByName(String name);

	List<Student> findByMarksBetween(double min, double max);

	List<Student> findByMarksGreaterThan(double marks);
	@Query("select s from  Student s where s.name=:name AND s.marks=:marks")
	List<Student> findByNameAndMarksGreaterthan(@Param("name") String name, @Param("marks") double marks);

	
	
	boolean existsByEmail(String email);
}
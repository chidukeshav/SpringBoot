package com.jsp.SpringBootCRUD.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.SpringBootCRUD.entity.Student;

public interface Student_repo extends JpaRepository<Student, Integer> {

}
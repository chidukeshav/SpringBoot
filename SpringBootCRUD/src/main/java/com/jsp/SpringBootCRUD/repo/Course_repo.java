package com.jsp.SpringBootCRUD.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.SpringBootCRUD.entity.Course;

public interface Course_repo extends JpaRepository<Course, Integer> {

}

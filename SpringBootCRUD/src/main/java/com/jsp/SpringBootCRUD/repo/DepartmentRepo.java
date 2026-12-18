package com.jsp.SpringBootCRUD.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.SpringBootCRUD.entity.Depertment;

public interface DepartmentRepo extends JpaRepository<Depertment, Integer> {

	Optional<Depertment> findByDname(String dname);

}

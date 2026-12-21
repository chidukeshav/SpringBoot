package com.jsp.SpringBootCRUD.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data

public class Depertment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String dname;

	@OneToMany(mappedBy = "depertment", cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	@JsonManagedReference
	List<Student> studentlist = new ArrayList<Student>();
}

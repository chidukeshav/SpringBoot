package com.jsp.SpringBootCRUD.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ad_id;
	private String city;
	private String adress;
	private long pincode;

	@OneToOne(mappedBy = "address")
	@JsonBackReference
	private Student student;
}

package com.jsp.SpringBootCRUD.entity;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
	
	@NotBlank(message = "name Should Be Empty")
	@Size(min=3,max=20, message="name Should have the length between 3 to 20")
private String name;
	
	@NotNull(message = "age should not be null")
	@Positive(message = "age should be positive")
	@Min(value=18)
private int age;
	
	@NotNull(message = "marks should not be null")
	@Positive(message = "marks should be positive")
private double marks;
	
	@NotBlank(message = "password should not be empty")
	@Pattern(regexp="^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,20}$")
	private String password;
	
	@Email(message = "Email should be proper format")
	private String email;
	
	@Positive(message = "mobile number should be positive")
	@Pattern(regexp="^[0-9]{10}$")
	private String mobile;
	
	private String Otp;
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn
	@JsonManagedReference
	private Address address;
	
	
	@ManyToOne
	@JoinColumn
	@JsonBackReference
	private Depertment depertment;
	
	@ManyToMany
	@JoinTable(name = "student_courselist",joinColumns = @JoinColumn(name = "student_id"), inverseJoinColumns = @JoinColumn(name = "course_cid"))
	private List<Course> courses = new ArrayList<Course>();
	
	
	
	
}
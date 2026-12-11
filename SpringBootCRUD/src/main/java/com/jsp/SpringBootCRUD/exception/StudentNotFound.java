package com.jsp.SpringBootCRUD.exception;

public class StudentNotFound extends RuntimeException {
	@Override
	public String getMessage() {
		return "Student Not Found";
	}

}

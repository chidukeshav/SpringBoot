package com.jsp.SpringBootCRUD.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
	@ExceptionHandler(StudentNotFound.class)
	public String snf(StudentNotFound s) {
		return s.getMessage();
	}

}

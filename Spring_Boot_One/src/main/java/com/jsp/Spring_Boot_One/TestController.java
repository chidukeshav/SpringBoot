package com.jsp.Spring_Boot_One;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/text")
public class TestController {
	@GetMapping("/wel")
	public String welcome() {
		return "Wellcome";
	}
	@PostMapping("/in")
	public String insert() {
		return "Data saved";
	}
}

package com.wook.project.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

	@GetMapping("/test")
	public String getMethodName() {
		return "test";
	}
	@PostMapping("/greeting")
	public String postMethodName() {
		return "greeting";
	}
	
	
	
}

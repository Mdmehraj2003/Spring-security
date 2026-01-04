package com.pw.controller;

import javax.naming.AuthenticationException;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class UserController {

	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	@GetMapping("/hello")
	public String sayHello() {
		return "hello";
	}
	
	@GetMapping("/admin/hello")
	public String sayAdminHello() {
		return "hello admin";
	}
	@GetMapping("/user/hello")
	public String sayUserHello() {
		return "hello users";
	}
	
	@PostMapping("")
	public String login(@RequestBody LoginRequest loginRequest) {
		Authentication authentication;
		try {
			
			
		}catch (AuthenticationException e) {
			e.printStackTrace();
		}
		
	}
	
}

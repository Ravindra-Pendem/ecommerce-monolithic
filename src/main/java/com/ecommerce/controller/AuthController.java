package com.ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.dto.ApiResponse;
import com.ecommerce.dto.LoginRequest;
import com.ecommerce.dto.LoginResponse;
import com.ecommerce.dto.UserRegistrationRequest;
import com.ecommerce.service.JwtService;
import com.ecommerce.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	private final UserService userService;
	private final JwtService jwtService;
	
	@PostMapping("/register")
	public ResponseEntity<ApiResponse> register(
	        @Valid
	        @RequestBody UserRegistrationRequest request) {

	    return ResponseEntity.ok(
	            userService.register(request));
	}
	
	@GetMapping("/token")
	public String generateToken() {

	    return jwtService.generateToken(
	            "ravindra@gmail.com",
	            "USER");
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(
	        @Valid
	        @RequestBody LoginRequest request) {

	    return ResponseEntity.ok(
	            userService.login(request));
	}
	
}

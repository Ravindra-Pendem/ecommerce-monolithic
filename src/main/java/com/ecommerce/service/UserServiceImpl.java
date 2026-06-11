package com.ecommerce.service;


import java.time.LocalDateTime;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.ApiResponse;
import com.ecommerce.dto.LoginRequest;
import com.ecommerce.dto.LoginResponse;
import com.ecommerce.dto.UserRegistrationRequest;
import com.ecommerce.entity.User;
import com.ecommerce.exception.UserAlreadyExistsException;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.role.Role;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;

	@Override
	public ApiResponse register(UserRegistrationRequest request) {
		
		if(userRepository.existsByEmail(request.getEmail())) {
			throw new UserAlreadyExistsException("Email already exists");
		}
		
		User user = User.builder()
						.firstName(request.getFirstName())
						.lastName(request.getLastName())
						.email(request.getEmail())
						.password(
								passwordEncoder.encode(request.getPassword())
								)
						.role(Role.USER)
						.createdAt(LocalDateTime.now())
						.build();
		userRepository.save(user);
		
	    return ApiResponse.builder()
	            .success(true)
	            .message("User registered successfully")
	            .build();
	}
	
	@Override
	public LoginResponse login(
	        LoginRequest request) {

	    authenticationManager.authenticate(

	            new UsernamePasswordAuthenticationToken(

	                    request.getEmail(),

	                    request.getPassword()
	            )
	    );

	    User user =
	            userRepository.findByEmail(
	                    request.getEmail())
	                    .orElseThrow();

	    String token =
	            jwtService.generateToken(

	                    user.getEmail(),

	                    user.getRole().name());

	    return LoginResponse.builder()

	            .token(token)

	            .email(user.getEmail())

	            .role(user.getRole().name())

	            .build();
	}

}

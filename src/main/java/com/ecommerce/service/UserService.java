package com.ecommerce.service;

import com.ecommerce.dto.ApiResponse;
import com.ecommerce.dto.LoginRequest;
import com.ecommerce.dto.LoginResponse;
import com.ecommerce.dto.UserRegistrationRequest;

public interface UserService {
	
	ApiResponse register(UserRegistrationRequest request);
	LoginResponse login(LoginRequest request);
}

package com.ecommerce.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.ecommerce.security.JwtAuthenticationFilter;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
	
	private final JwtAuthenticationFilter jwtAuthenticationFilter;
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {
		

		http
	    .cors(Customizer.withDefaults())

	    .csrf(csrf -> csrf.disable())

	    .exceptionHandling(exception ->
	            exception.authenticationEntryPoint(

	                    (request, response, authException) ->

	                            response.sendError(
	                                    HttpServletResponse.SC_UNAUTHORIZED,
	                                    "Unauthorized"
	                            )
	            )
	    )

	    .authorizeHttpRequests(auth ->
	            auth

	            .requestMatchers(
	                    "/api/auth/register",
	                    "/api/auth/login",
	                    "/api/auth/token"
	            )

	            .permitAll()

	            .anyRequest()

	            .authenticated()
	    )

	    .addFilterBefore(
	            jwtAuthenticationFilter,
	            UsernamePasswordAuthenticationFilter.class
	    );

        return http.build();
    }
	
	@Bean
	public AuthenticationManager
	authenticationManager(
	        AuthenticationConfiguration config)
	        throws Exception {

	    return config.getAuthenticationManager();
	}
	
}

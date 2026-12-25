package com.tomato.service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tomato.dto.RegisterRequest;
import com.tomato.entity.User;
import com.tomato.respository.UserRepository;


@Service

public class AuthService {
	

	    private final UserRepository userRepository;
	    private final PasswordEncoder passwordEncoder;

	    public AuthService(
	            UserRepository userRepository,
	            PasswordEncoder passwordEncoder) {

	        this.userRepository = userRepository;
	        this.passwordEncoder = passwordEncoder;
	    }

	    public User register(RegisterRequest request) {

	        if (userRepository.existsByEmail(request.getEmail())) {
	            throw new IllegalArgumentException(
	                "Email already registered"
	            );
	        }

	        User user = new User();

	        user.setUsername(request.getUsername());
	        user.setEmail(request.getEmail());

	        user.setPassword(
	            passwordEncoder.encode(request.getPassword())
	        );

	        user.setRole(request.getRole());

	        return userRepository.save(user);
	    }
	}



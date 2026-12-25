package com.tomato.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.tomato.dto.RegisterRequest;
import com.tomato.entity.User;
import com.tomato.service.AuthService;

@RestController
@RequestMapping("/api/auth")

public class AuthController1 {
	
	

	    private AuthService authService = null;

	    public void AuthController(AuthService authService) {
	        this.authService = authService;
	    }

	    @PostMapping("/register")
	    public ResponseEntity<String> register(
	            @Valid @RequestBody RegisterRequest request) {

	        User user = authService.register(request);

	        return ResponseEntity.ok(
	            "User registered successfully. ID: " + user.getId()
	        );
	    }
	}



package com.tomato.controller;
import com.tomato.security.JwtService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")

public class AuthController {
	

	    private final JwtService jwtService;

	    public AuthController(JwtService jwtService) {
	        this.jwtService = jwtService;
	    }

	    @PostMapping("/login")
	    public String login() {

	        String email = "reethushree294@gmail.com";

	        String token = jwtService.generateToken(email);

	        return token;
	    }
	}



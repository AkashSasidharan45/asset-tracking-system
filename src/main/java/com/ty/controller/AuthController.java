package com.ty.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

	    @PostMapping("/login")
	    public String login(@RequestBody Map<String, String> data) {

	        String username = data.get("username");
	        String password = data.get("password");

	        if ("admin".equals(username) && "admin123".equals(password)) {
	            return "Login success";
	        }

	        return "Invalid login";
	    }

	    @PostMapping("/logout")
	    public String logout() {
	        return "Logout success";
	    }
	}


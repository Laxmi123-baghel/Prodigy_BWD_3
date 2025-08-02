	package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entities.User;
import com.example.demo.services.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class MyController {
	
	@Autowired
	private UserService UService;
	
	@GetMapping("/regPage")
	public String openRegPage(Model model)
	{
		model.addAttribute("user", new User());
		return "register";
	}
	
	@PostMapping("/regForm")
	public String submitRegForm(@ModelAttribute("user") User user, Model model)
	{
		boolean status = UService.registerUser(user);
		if(status)
		{
			model.addAttribute("successMsg", "User registered successfully");
		}
		else
		{
			model.addAttribute("errorMsg", "User not registered due to some errror");
		}
		return "register";
	}
	@GetMapping("/loginpage")
	public String openLoginPage(Model model)
	{
		model.addAttribute("user", new User());
		return "login";
	}
	
	@PostMapping("/loginForm")
	public String submitLoginForm(@ModelAttribute("user")  User user, Model model)
	{
		User validUser = UService.loginUser(user.getEmail(), user.getPassword());
		
		if(validUser != null)
		{
			model.addAttribute("modelName", validUser.getName());
			return "profile";
		}
		else
		{
			model.addAttribute("errorMsg", "Email id and password did not matched");
			return "login";
		}
	}
	
	@GetMapping("/logout")
	public String logout(HttpServletRequest request)
	{
		HttpSession session = request.getSession(false);
		if(session != null)
		{
			session.invalidate();
		}
		return "redirect:/loginpage";
	}

}

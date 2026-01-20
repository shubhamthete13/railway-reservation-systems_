package com.example.railway.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.railway.entity.Customer;

@Controller
@RequestMapping("/railway")
public class PageController {
		
	
	@GetMapping("/home")
	public String home() {
		return "index";
	}
	
	@GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("customer", new Customer());  // Correctly adding customer object
        return "register";  // Returns the register.html page
    }
	
	@GetMapping("/login")
	public String Login() {
		System.out.println("Hello");
		return "login";
	}
	

	@GetMapping("/admindashboard")
	public String admindash() {
		return "AdminDashboard";
	}


	@GetMapping("/contact")
	public  String contact() {
		return "contact";
	}

	
	

}

package com.example.railway.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.example.railway.dto.LoginDTO;
import com.example.railway.entity.Customer;
//import com.example.railway.repository.CustomerRepository;
import com.example.railway.service.CustomerService;

import jakarta.servlet.http.HttpSession;
	
@Controller
@RequestMapping("/api/customer")
public class CustomerController {
	
	@Autowired
	CustomerService custservice; 
	
	@PostMapping("/login")
	public String loginUser(@RequestParam String email, @RequestParam String password, @RequestParam String role, HttpSession session, Model model) {
	    System.out.println("Username: " + email);
	   
	    String verify = custservice.authenticate(email, password, role);
	    LoginDTO loginDTO = new LoginDTO(email, password, role);
	    LoginDTO response = custservice.logincustomer(loginDTO, session);

	    if (verify.equals("True")) {
	        if (role.equalsIgnoreCase("ADMIN")) {
	            return "AdminDashboard";  // Redirect to Admin Dashboard
	        } else if (role.equalsIgnoreCase("USER")) {
	            Customer customer = custservice.findByEmail(email);
	            session.setAttribute("customerId", customer.getCustId());  // Set session attribute for user
	            model.addAttribute("customer", customer);  // Add customer to the model
	            return "UserDashboard";  // Redirect to User Dashboard
	        }
	    }

	    model.addAttribute("error", "Invalid email or password");
	    return "login";  // Redirect back to login page if authentication fails
	}

	
	@PostMapping("/add")
    @ResponseStatus(code = HttpStatus.CREATED)
    public String addCustomer(@ModelAttribute Customer customer) {
		System.out.println("Received Customer: " + customer);

	    // Check if fields are populated
	   
	    System.out.println("First Name: " + customer.getFirstname());
	    System.out.println("Last Name: " + customer.getLastname());
	    System.out.println("Email: " + customer.getEmail());
	    System.out.println("Role: " + customer.getRole());
	    System.out.println("Phone Number: " + customer.getPhoneNumber());

        custservice.savecust(customer);
        return "login"; 
	}
	
	@GetMapping("/dashboard")
	public String showDashboard(Model model, @AuthenticationPrincipal Customer customer) {
	    Customer customer1 = custservice.findByEmail(customer.getFirstname());
	    model.addAttribute("customer", customer1);
	    return "UserDashboard";  // Thymeleaf template name
	}
	
	}

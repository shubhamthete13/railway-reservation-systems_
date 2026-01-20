package com.example.railway.serviceimp;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.railway.dto.LoginDTO;
import com.example.railway.entity.Customer;
import com.example.railway.repository.CustomerRepository;
import com.example.railway.service.CustomerService;

import jakarta.servlet.http.HttpSession;

@Service
public class CustomerImp implements CustomerService {
	
	@Autowired
	CustomerRepository custRepo;
	
	@Override
	public Customer savecust(Customer customer) {
		return custRepo.save(customer);
	}
	public LoginDTO logincustomer(LoginDTO logindto, HttpSession session) {
	    Customer cust1 = custRepo.findByEmail(logindto.getEmail());
	    
	    if (cust1 != null) {
	        if (cust1.getPassword().equals(logindto.getPassword())) {
	            // Store customer ID in session
	            session.setAttribute("custId", cust1.getCustId());
	            return new LoginDTO("Login Success", null, null);
	        } else {
	            return new LoginDTO("Password Not Match", null, null);
	        }
	    } else {
	        return new LoginDTO("Email Not Exists", null, null);
	    }
	}
	
	@Override
	public Customer findByEmail(String email) {
		
		return custRepo.findByEmail(email);
	}
	@Override
	public String authenticate(String email, String password, String role) {
		
		Customer customer = custRepo.findByEmail(email);
		
		if(customer != null && customer.getPassword().equals(password) && customer.getRole().equals(role))
		{
			return "True";
		}
		else
		{
			return "False";
		}
	}
	@Override
	public Customer getCustomerById(long customerId) {
	    // Use the customer repository to find a customer by ID
	    Optional<Customer> customer = custRepo.findById(customerId);

	    // If the customer exists, return it, otherwise return null
	    return customer.orElse(null);
	}
}
	






package com.example.railway.service;

import org.springframework.stereotype.Service;

import com.example.railway.dto.LoginDTO;
import com.example.railway.entity.Customer;

import jakarta.servlet.http.HttpSession;

@Service
public interface CustomerService {

	Customer savecust(Customer customer);

	LoginDTO logincustomer(LoginDTO logindto, HttpSession session);

	Customer findByEmail(String email);

	String authenticate(String email, String password, String role);
	
    public Customer getCustomerById(long customerId) ;



	


}

package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Customer;
import com.example.demo.service.CustomerService;

@RestController
public class CustomerController {

	CustomerService custSer;
	
	public CustomerController(CustomerService custSer) {
		super();
		this.custSer = custSer;
	}

	@PostMapping("/login")
	public String login(@RequestBody Customer cus) {
		
		if (custSer.validate(cus))
		{
			return "login success";
		}
		else 
		{
			return "login fail";
		}
	}
}

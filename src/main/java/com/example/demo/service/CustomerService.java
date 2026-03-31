package com.example.demo.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;


@Service
public class CustomerService implements CustomerServices {

    CustomerRepository cusRepo;

    public CustomerService(CustomerRepository cusRepo) {
        this.cusRepo = cusRepo;
    }

    @Override
    public boolean validate(Customer customer) {

        Optional<Customer> dbCustomer = cusRepo.findByUsername(customer.getUsername());

        if (dbCustomer.isPresent()) {
            return customer.getPassword().equals(dbCustomer.get().getPassword());
        }

        return false;
    }
}
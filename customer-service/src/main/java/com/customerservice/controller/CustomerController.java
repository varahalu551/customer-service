package com.customerservice.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.customerservice.entity.Customer;
import com.customerservice.service.CustomerService;

@RestController
public class CustomerController {
    
	@Autowired
	private CustomerService customerService;
	
	@GetMapping("/customers")
	public ResponseEntity<List<Customer>> fetchAllCustomer(){
		return ResponseEntity.ok(customerService.fetchAllCustomer());
	}
	
	@PostMapping("/customers")
	public ResponseEntity<Customer> createCustomer(@RequestBody Customer newCustomer){
		return ResponseEntity.ok(customerService.createCustomer(newCustomer));
	}
	
	@PutMapping("/customers/{id}")
	public ResponseEntity<Customer> updateCustomer(@RequestBody Customer updateCustomer, @PathVariable("id") Long id){
		return ResponseEntity.ok(customerService.updateCustomer(updateCustomer, id));
	}
	
	@GetMapping("/customer/{id}")
	public ResponseEntity<Optional<Customer>> getCustomerById(@PathVariable("id") Long id){
		return ResponseEntity.ok(customerService.getCustomerById(id));
	}
	
	@DeleteMapping("/customer/{id}")
	public ResponseEntity<String> deleteCustomer(@PathVariable("id") Long id){
		return ResponseEntity.ok(customerService.deleteCustomer(id));
	}
	
	
}

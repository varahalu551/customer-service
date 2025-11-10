package com.customerservice.service;

import java.util.List;
import java.util.Optional;

import com.customerservice.entity.Customer;

public interface CustomerService {

	 List<Customer> fetchAllCustomer();
	 Optional<Customer> getCustomerById(Long id);
	 Customer getCustomerByEmail(String email);
	 Customer createCustomer(Customer newCustomer);
	 Customer updateCustomer(Customer newCustomer ,Long id);
	 String deleteCustomer(Long id);
}

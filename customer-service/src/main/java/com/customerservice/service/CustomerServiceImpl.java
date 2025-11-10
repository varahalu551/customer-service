package com.customerservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.customerservice.entity.Customer;
import com.customerservice.exception.CustomerAlreadyExistsException;
import com.customerservice.exception.CustomerNotFoundException;
import com.customerservice.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	public CustomerServiceImpl(CustomerRepository customerRepository) {
		this.customerRepository=customerRepository;
	}

	@Override
	public List<Customer> fetchAllCustomer() {
		// Get All Customer Details
		return customerRepository.findAll();
	}

	@Override
	public Optional<Customer> getCustomerById(Long id) {
		 Optional<Customer> optCustomer=customerRepository.findById(id);
		 if(optCustomer.isEmpty()) {
			 throw new CustomerNotFoundException(id);
		 }
		 return optCustomer;
		 
	}

	@Override
	public Customer createCustomer(Customer newCustomer) {
		Customer customer = customerRepository.getCustomerByEmail(newCustomer.getEmail());
		if(customer!=null) {
			throw new CustomerAlreadyExistsException(newCustomer.getEmail());
		}
	   return customerRepository.save(newCustomer);
	}

	@Override
	public Customer updateCustomer(Customer newCustomer, Long id) {
		Optional<Customer> customerOptional= customerRepository.findById(id);
		Customer customerObj=null;
		if(customerOptional.isPresent()) {
			 customerObj = customerOptional.get();
			customerObj.setName(newCustomer.getName());
			customerObj.setEmail(newCustomer.getEmail());
			customerObj.setLocation(newCustomer.getLocation());
		}
		return customerRepository.save(customerObj);
	}

	@Override
	public String deleteCustomer(Long id) {
		Optional<Customer> customerOptional=customerRepository.findById(id);
		Customer custObj=null;
		String deleteMessage=null;
		if(customerOptional.isPresent()) {
			custObj=customerOptional.get();
			customerRepository.delete(custObj);
			deleteMessage="Customer Successfully Deleted for id "+id;
		}
		return deleteMessage;
		
	}

	@Override
	public Customer getCustomerByEmail(String email) {
		// TODO Auto-generated method stub
		return customerRepository.getCustomerByEmail(email);
	}

}

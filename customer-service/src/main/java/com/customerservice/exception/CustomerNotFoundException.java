package com.customerservice.exception;

public class CustomerNotFoundException extends RuntimeException {
	
	public CustomerNotFoundException(Long id) {
		super("Customer Not found  for id "+id);
	} 

}

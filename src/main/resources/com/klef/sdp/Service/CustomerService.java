package com.klef.sdp.service;

import java.util.List;

import com.klef.sdp.entity.Customer;

public interface CustomerService {
	
	public String addCustomer(Customer c);
	public String deleteCustomer(int id); //Customer id
	public String updateCustomer(Customer c);
	public Customer displayCustomerById();
	public List<Customer> displayAllCustomer();

}
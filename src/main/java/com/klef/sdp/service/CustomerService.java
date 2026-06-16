package com.klef.sdp.service;

import java.util.List;

import com.klef.sdp.entity.Customer;

public interface CustomerService {

    public String addCustomer(Customer c);

    public String deleteCustomer(int id);

    public String updateCustomer(Customer c);

    public Customer displayCustomerById(int id);

    public List<Customer> displayAllCustomers();
}
package com.klef.sdp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.sdp.entity.Customer;
import com.klef.sdp.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository repo;

    @Override
    public String addCustomer(Customer c) {
        repo.save(c);
        return "Customer Added Successfully";
    }

    @Override
    public String deleteCustomer(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Customer with ID " + id + " Deleted Successfully";
        } else {
            return "Customer ID Not Found";
        }
    }

    @Override
    public String updateCustomer(Customer c) {
        Optional<Customer> optional = repo.findById(c.getId());

        if (optional.isPresent()) {
            Customer customer = optional.get();

            customer.setName(c.getName());
            customer.setGender(c.getGender());
            customer.setSalary(c.getSalary());
            customer.setEmail(c.getEmail());
            customer.setContact(c.getContact());
            customer.setLocation(c.getLocation());

            repo.save(customer);

            return "Customer Updated Successfully";
        } else {
            return "Customer ID Not Found";
        }
    }

    @Override
    public Customer displayCustomerById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public List<Customer> displayAllCustomers() {
        return repo.findAll();
    }
}
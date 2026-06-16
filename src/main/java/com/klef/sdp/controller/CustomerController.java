package com.klef.sdp.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.klef.sdp.entity.Customer;
import com.klef.sdp.service.CustomerService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/customerapi")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @GetMapping("/")
    public String demo() {
        return "Full Stack SDP Project";
    }

    @GetMapping("/demo")
    public String demo1() {
        return "S8 Section DBSEDBD";
    }

    @PostMapping("/add")
    public ResponseEntity<String> addCustomer(@RequestBody Customer c) {
        String output = service.addCustomer(c);
        return ResponseEntity.status(201).body(output);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<Customer>> displayAllCustomers() {
        return ResponseEntity.ok(service.displayAllCustomers());
    }

    @GetMapping("/display/{id}")
    public ResponseEntity<Customer> displayCustomerById(@PathVariable int id) {
        Customer customer = service.displayCustomerById(id);
        if (customer != null) {
            return ResponseEntity.ok(customer);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateCustomer(@RequestBody Customer c) {
        String output = service.updateCustomer(c);
        return ResponseEntity.ok(output);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable int id) {
        String output = service.deleteCustomer(id);
        return ResponseEntity.ok(output);
    }
}
package com.klef.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.sdp.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

}
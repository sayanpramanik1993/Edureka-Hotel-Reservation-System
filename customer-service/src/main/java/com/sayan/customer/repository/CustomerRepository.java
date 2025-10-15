package com.sayan.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sayan.customer.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {}

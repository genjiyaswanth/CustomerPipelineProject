package com.genji.yaswanth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.genji.yaswanth.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, String> {

}

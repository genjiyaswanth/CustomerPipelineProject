package com.genji.yaswanth.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.genji.yaswanth.entity.Customer;
import com.genji.yaswanth.repository.CustomerRepository;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

	 @Autowired
	    private CustomerRepository repo;

	    @GetMapping
	    public Page<Customer> getCustomers(Pageable pageable) {
	        return repo.findAll(pageable);
	    }

	    @GetMapping("/{id}")
	    public Customer getById(@PathVariable String id) {
	        return repo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Customer not found"));
	    }
}

package com.genji.yaswanth.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.genji.yaswanth.exceptions.CustomerNotFoundException;
import com.genji.yaswanth.exceptions.PageException;
import com.genji.yaswanth.service.ICustomerService;

@RestController
@RequestMapping("/api")
public class CustomerController {
	
	@Autowired
	private ICustomerService service;
	
	@GetMapping("/customers")
	public ResponseEntity<?> getCustomers(@RequestParam Integer page, @RequestParam Integer limit){
		ResponseEntity<?> response = null;
		try {
			Map<String, Object> map = service.getCustomers(page, limit);
			response = new ResponseEntity<>(map,HttpStatus.OK);
		}
		catch(PageException pe) {
			throw pe;
		}
		catch(Exception ex) {
			Map<String,Object> error = new HashMap<>();
			error.put("error", "Exception in fetching customer details: " + ex.getMessage());
			response = new ResponseEntity<>(error,
					HttpStatus.INTERNAL_SERVER_ERROR
					);
		}
		return response;
	}
	
	@GetMapping("/customers/{id}")
	public ResponseEntity<?> getCustomerById(@PathVariable String id){
		ResponseEntity<?> response = null;
		try {
			response = new ResponseEntity<>(service.getCustomerById(id), HttpStatus.OK);
		}
		catch(CustomerNotFoundException cnfx) {
			throw cnfx;
		}
		catch(Exception ex) {
			Map<String,Object> error = new HashMap<>();
			error.put("error", "Exception in fetching customer details: " + ex.getMessage());
			response = new ResponseEntity<>(error,
					HttpStatus.INTERNAL_SERVER_ERROR
					);
		}
		return response;
	}
	@GetMapping("/health")
    		public String health() {
        	return "OK";
    	}
}

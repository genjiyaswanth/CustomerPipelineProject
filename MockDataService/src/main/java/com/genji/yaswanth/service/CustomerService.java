package com.genji.yaswanth.service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import com.genji.yaswanth.exceptions.CustomerNotFoundException;
import com.genji.yaswanth.exceptions.PageException;
import com.genji.yaswanth.model.Customer;

import jakarta.annotation.PostConstruct;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
@Service
public class CustomerService implements ICustomerService {
	
	private List<Customer> customerList = new ArrayList<>();
	
	@PostConstruct
	public void loadJsonData() {
		try {
			ObjectMapper mapper = new ObjectMapper();
			Resource resource = new ClassPathResource("customers.json");
			InputStream inputStream = resource.getInputStream();
			customerList = mapper.readValue(inputStream, new TypeReference<List<Customer>>() {});
			
		}
		catch(Exception ex) {
			throw new RuntimeException("Unable to load JSON data", ex);
		}
	}

	@Override
	public Map<String, Object> getCustomers(int page, int limit) {
		if(page<=0 || limit<=0) {
			throw new PageException("Page and Limit should be positive Integer");
		}
		
		int start = (page-1)*limit;
		if(start>=customerList.size()) {
			return Map.of(
					"data",Collections.emptyList(),
					"total", customerList.size(),
					"page",page,
					"limit",limit
					);
		}
		
		int end = Math.min(start+limit, customerList.size());
		List<Customer> data = customerList.subList(start, end);
		
		return Map.of(
				"data",data,
				"total",customerList.size(),
				"page",page,
				"limit",limit
				);
	}

	@Override
	public Customer getCustomerById(String id) {
		Optional<Customer> opt =customerList.stream().filter(c->c.getCustomer_id().equals(id)).findAny();
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new CustomerNotFoundException("Customer with ID:"+id+" is not present");
		}
		
	}

}

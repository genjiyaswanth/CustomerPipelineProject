package com.genji.yaswanth.service;

import java.util.Map;

import com.genji.yaswanth.model.Customer;

public interface ICustomerService {
	Map<String, Object> getCustomers(int page, int limit);
	Customer getCustomerById(String id);
}

package com.genji.yaswanth.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.genji.yaswanth.entity.Customer;
import com.genji.yaswanth.repository.CustomerRepository;

@Service
public class IngestionService implements IIngestionService {

	@Autowired
	private RestTemplate restTemplate;
	@Autowired
	private CustomerRepository repository;
	
	private final String baseUrl = "http://localhost:5000/api/customers";
	@Override
	public int ingest() {
		int page = 1;
		int limit = 5;
		int totalProcessed = 0;
		while(true) {
			String url = baseUrl + "?page=" + page + "&limit=" + limit;
			ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
			Map body = response.getBody();
			@SuppressWarnings("unchecked")
			//List<Customer> data=(List<Customer>)body.get("data");
			List<Map<String, Object>> data = (List<Map<String, Object>>) body.get("data");
			if(data==null || data.isEmpty())break;
			for(Map<String,Object> item : data) {
				Customer customer = mapToEntity(item);
				repository.save(customer);
				totalProcessed++;
			}
			page++;
		}
		return totalProcessed;
	}
	private Customer mapToEntity(Map<String, Object> item) {

        Customer c = new Customer();

        c.setCustomerId((String) item.get("customer_id"));
        c.setFirstName((String) item.get("first_name"));
        c.setLastName((String) item.get("last_name"));
        c.setEmail((String) item.get("email"));
        c.setPhone((String) item.get("phone"));
        c.setAddress((String) item.get("address"));

        c.setDateOfBirth(LocalDate.parse((String) item.get("date_of_birth")));
        c.setAccountBalance(new BigDecimal(item.get("account_balance").toString()));
        c.setCreatedAt(LocalDateTime.parse((String) item.get("created_at")));

        return c;
    }

}

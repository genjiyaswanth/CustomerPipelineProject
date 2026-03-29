package com.genji.yaswanth.controler;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.genji.yaswanth.service.IIngestionService;

@RestController
@RequestMapping("/api")
public class IngestionController {
	@Autowired
	private IIngestionService service;
	
	  @PostMapping("/ingest")
	    public Map<String, Object> ingest() {

	        int count = service.ingest();

	        return Map.of(
	                "status", "success",
	                "records_processed", count
	        );
	    }
}

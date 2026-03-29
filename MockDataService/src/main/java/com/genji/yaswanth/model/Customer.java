package com.genji.yaswanth.model;

import lombok.Data;

@Data
public class Customer {
	private String customer_id;
	private String first_name;
    private String last_name;
    private String email;
    private String phone;
    private String address;
    private String date_of_birth;
    private double account_balance;
    private String created_at;
}

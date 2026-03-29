package com.genji.yaswanth.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="customer")
@Data
public class Customer {
	@Id
	private String customerId;

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;

    private LocalDate dateOfBirth;
    private BigDecimal accountBalance;
    private LocalDateTime createdAt;

}

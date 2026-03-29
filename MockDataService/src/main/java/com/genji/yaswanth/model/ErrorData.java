package com.genji.yaswanth.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorData {

	private String message;
	private Integer status;
	private String dateTime;
	private String model;

}

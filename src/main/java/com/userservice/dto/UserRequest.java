package com.userservice.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {
	
	private String name;
	private String email;
	private String phoneNumber;
	private BigDecimal salary;
	
	private AddressRequest addressRequest;

}

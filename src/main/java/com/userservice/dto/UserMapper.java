package com.userservice.dto;

import org.springframework.stereotype.Component;

import com.userservice.entity.Address;
import com.userservice.entity.User;

@Component
public class UserMapper {

	public User toEntity(UserRequest request) {

		Address address = new Address();

		address.setVillage(request.getAddressRequest().getVillage());
		address.setCity(request.getAddressRequest().getCity());
		address.setState(request.getAddressRequest().getState());
		address.setPincode(request.getAddressRequest().getPincode());

		User user = new User();

		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setPhoneNumber(request.getPhoneNumber());
		user.setSalary(request.getSalary());
		user.setAddress(address);

		return user;

	}

	public UserResponse toResponse(User user) {

		AddressResponse address = new AddressResponse();

		address.setVillage(user.getAddress().getVillage());
		address.setCity(user.getAddress().getCity());
		address.setState(user.getAddress().getState());
		address.setPincode(user.getAddress().getPincode());

		UserResponse response = new UserResponse();

		response.setName(user.getName());
		response.setEmail(user.getEmail());
		response.setId(user.getId());
		response.setPhoneNumber(user.getPhoneNumber());
		response.setSalary(user.getSalary());
		response.setCreatedAt(user.getCreatedAt());
		response.setUpdatedAt(user.getUpdatedAt());
		response.setAddressRes(address);

		return response;

	}

	public void updateEntity(UserRequest data, User user) {

		user.setName(data.getName());
		user.setEmail(data.getEmail());
		user.setPhoneNumber(data.getPhoneNumber());
		user.setSalary(data.getSalary());

		Address addess = new Address();
		
		addess.setVillage(data.getAddressRequest().getVillage());
		addess.setCity(data.getAddressRequest().getCity());
		addess.setState(data.getAddressRequest().getState());
		addess.setPincode(data.getAddressRequest().getPincode());
		
		user.setAddress(addess);
		
	}
}

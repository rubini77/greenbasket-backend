package com.hcl.ecommerce.util;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hcl.ecommerce.entity.User;
import com.hcl.ecommerce.payload.RegisterRequestDTO;
import com.hcl.ecommerce.payload.RegisterResponseDTO;
import com.hcl.ecommerce.payload.UserRequestDTO;
import com.hcl.ecommerce.payload.UserResponseDTO;

@Component
public class UserConverter {
	@Autowired
	private ModelMapper modelMapper;

	public UserResponseDTO convertToResponseDto(User User) {
	    return modelMapper.map(User, UserResponseDTO.class);
	}

	public User convertToEntity(UserRequestDTO UserRequest) {
	    return modelMapper.map(UserRequest, User.class);
	}
	
	public RegisterResponseDTO convertToRegisterResponseDto(User User) {
	    return modelMapper.map(User, RegisterResponseDTO.class);
	}
	
	public User convertToEntity(RegisterRequestDTO registerRequest) {
	    return modelMapper.map(registerRequest, User.class);
	}
}

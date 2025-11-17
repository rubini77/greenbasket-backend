package com.hcl.ecommerce.util;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hcl.ecommerce.entity.Order;
import com.hcl.ecommerce.payload.OrderRequestDTO;
import com.hcl.ecommerce.payload.OrderResponseDTO;

@Component
public class OrderConverter {
	@Autowired
	private ModelMapper modelMapper;

	public OrderResponseDTO convertToResponseDto(Order order) {
	    return modelMapper.map(order, OrderResponseDTO.class);
	}

	public Order convertToEntity(OrderRequestDTO orderRequest) {
	    return modelMapper.map(orderRequest, Order.class);
	}
}

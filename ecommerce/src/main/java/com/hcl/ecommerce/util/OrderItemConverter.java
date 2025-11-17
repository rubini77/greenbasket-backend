package com.hcl.ecommerce.util;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hcl.ecommerce.entity.OrderItem;
import com.hcl.ecommerce.payload.OrderItemRequestDTO;
import com.hcl.ecommerce.payload.OrderItemResponseDTO;

@Component
public class OrderItemConverter {
	@Autowired
	private ModelMapper modelMapper;

	public OrderItemResponseDTO convertToResponseDto(OrderItem orderItem) {
	    return modelMapper.map(orderItem, OrderItemResponseDTO.class);
	}

	public OrderItem convertToEntity(OrderItemRequestDTO orderItemRequest) {
	    return modelMapper.map(orderItemRequest, OrderItem.class);
	}
}
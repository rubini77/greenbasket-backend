package com.hcl.ecommerce.util;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hcl.ecommerce.entity.CartItem;
import com.hcl.ecommerce.payload.CartItemRequestDTO;
import com.hcl.ecommerce.payload.CartItemResponseDTO;

@Component
public class CartItemConverter {
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private ProductConverter productConverter;

	public CartItemResponseDTO convertToResponseDto(CartItem cartItem) {
		CartItemResponseDTO response = new CartItemResponseDTO();
		response.setCartItemId(cartItem.getCartItemId());
		response.setProduct(productConverter.convertToResponseDto(cartItem.getProduct()));
		response.setQuantity(cartItem.getQuantity());
		response.setDiscount(cartItem.getDiscount());
		response.setSpecialProductPrice(cartItem.getProductPrice());
		return response;
	}

	public CartItem convertToEntity(CartItemRequestDTO cartItemRequest) {
	    return modelMapper.map(cartItemRequest, CartItem.class);
	}
}

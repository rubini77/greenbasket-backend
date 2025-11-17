package com.hcl.ecommerce.util;

import org.hibernate.validator.internal.util.stereotypes.Lazy;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hcl.ecommerce.entity.Cart;
import com.hcl.ecommerce.payload.CartRequestDTO;
import com.hcl.ecommerce.payload.CartResponseDTO;

@Component
public class CartConverter {
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	@Lazy
	private UserConverter userConverter;
	
	@Autowired
	@Lazy
	private CartItemConverter cartItemConverter;

	public CartResponseDTO convertToResponseDto(Cart Cart) {
		CartResponseDTO cartResponse = new CartResponseDTO();
		cartResponse.setId(Cart.getId());
		cartResponse.setUser(userConverter.convertToResponseDto(Cart.getUser()));
		cartResponse.setCartItems(Cart.getCartItems().stream().map(cartItemConverter::convertToResponseDto).toList());
		cartResponse.setTotalPrice(Cart.getTotalPrice());
		
	    return modelMapper.map(Cart, CartResponseDTO.class);
	}

	public Cart convertToEntity(CartRequestDTO CartRequest) {
	    return modelMapper.map(CartRequest, Cart.class);
	}
}

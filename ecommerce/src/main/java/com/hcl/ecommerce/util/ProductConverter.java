package com.hcl.ecommerce.util;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hcl.ecommerce.entity.Product;
import com.hcl.ecommerce.payload.ProductRequestDTO;
import com.hcl.ecommerce.payload.ProductResponseDTO;

@Component
public class ProductConverter {
	@Autowired
	private ModelMapper modelMapper;

	public ProductResponseDTO convertToResponseDto(Product product) {
		ProductResponseDTO response = new ProductResponseDTO();
		response.setId(product.getId());
		response.setCategory(product.getCategory());
		response.setProductName(product.getProductName());
		response.setImage(product.getImage());
		response.setBrandName(product.getBrandName());
		response.setQuantity(product.getQuantity());
		response.setProductPrice(product.getPrice());
		response.setDiscount(product.getDiscount());
		response.setSpecialPrice(product.getSpecialPrice());
	    return response;
	}

	public Product convertToEntity(ProductRequestDTO productRequest) {
	    return modelMapper.map(productRequest, Product.class);
	}

}

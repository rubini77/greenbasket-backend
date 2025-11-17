package com.hcl.ecommerce.service;

import java.util.List;
import com.hcl.ecommerce.payload.CartRequestDTO;
import com.hcl.ecommerce.payload.CartResponseDTO;

/**
 * Service interface for shopping cart operations including creation,
 * retrieval, and deletion of carts.
 * 
 * @author Rubini S
 * @version 1.0
 */
public interface CartService {
    
    CartResponseDTO createCart(CartRequestDTO cartRequest);
    
    List<CartResponseDTO> getAllCarts();

    void deleteCart(Long cartId);
    
    CartResponseDTO getCartById(Long cartId);
    
    CartResponseDTO getCartByUserId(Long userId);
}
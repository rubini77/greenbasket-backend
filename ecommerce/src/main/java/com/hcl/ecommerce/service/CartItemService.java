package com.hcl.ecommerce.service;

import java.util.List;
import com.hcl.ecommerce.payload.CartItemRequestDTO;
import com.hcl.ecommerce.payload.CartItemResponseDTO;
import com.hcl.ecommerce.payload.CartResponseDTO;

/**
 * Service interface for cart item operations including adding, retrieving,
 * updating, and deleting items from shopping carts.
 * 
 * @author Rubini S
 * @version 1.0
 */
public interface CartItemService {
    
    CartItemResponseDTO addCartItem(Long cartId, CartItemRequestDTO dto);
    
    List<CartItemResponseDTO> getItemsByCartId(Long cartId);
    
    CartResponseDTO updateProductQuantityInCart(Long cartId, Long cartItemId, Integer newQuantity);
    
    void updateProductInCart(Long cartId, Long cartItemId);
    
    String deleteCartItem(Long cartId, Long productId);
    
    String clearCart(Long cartId);
}
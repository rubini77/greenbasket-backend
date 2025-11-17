package com.hcl.ecommerce.payload;

import java.util.List;

/**
 * Data Transfer Object for cart responses.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class CartResponseDTO {
    private Long id;
    private UserResponseDTO user;
    private List<CartItemResponseDTO> cartItems;
    private Double totalPrice;
    
    public CartResponseDTO() {
    }
    
    public CartResponseDTO(Long id, UserResponseDTO user, List<CartItemResponseDTO> cartItems, Double totalPrice) {
        this.id = id;
        this.user = user;
        this.cartItems = cartItems;
        this.totalPrice = totalPrice;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public UserResponseDTO getUser() {
        return user;
    }
    
    public void setUser(UserResponseDTO user) {
        this.user = user;
    }
    
    public List<CartItemResponseDTO> getCartItems() {
        return cartItems;
    }
    
    public void setCartItems(List<CartItemResponseDTO> cartItems) {
        this.cartItems = cartItems;
    }
    
    public Double getTotalPrice() {
        return totalPrice;
    }
    
    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }
    
    @Override
    public String toString() {
        return "CartResponseDTO [id=" + id + ", user=" + user + ", cartItems=" + cartItems + 
               ", totalPrice=" + totalPrice + "]";
    }
}
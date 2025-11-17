package com.hcl.ecommerce.payload;

import jakarta.validation.constraints.NotNull;

/**
 * Data Transfer Object for cart creation requests.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class CartRequestDTO {
    
    @NotNull(message = "User ID is required")
    private Long userId;
    
    public CartRequestDTO() {
    }
    
    public CartRequestDTO(Long userId) {
        this.userId = userId;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    @Override
    public String toString() {
        return "CartRequestDTO [userId=" + userId + "]";
    }
}
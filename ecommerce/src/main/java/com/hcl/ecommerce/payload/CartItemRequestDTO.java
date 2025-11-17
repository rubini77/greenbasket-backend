package com.hcl.ecommerce.payload;

/**
 * Data Transfer Object for cart item requests.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class CartItemRequestDTO {
    private Long productId;
    private Integer quantity;
    
    public CartItemRequestDTO() {
    }
    
    public CartItemRequestDTO(Long productId, Integer quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }
    
    public Long getProductId() {
        return productId;
    }
    
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    
    @Override
    public String toString() {
        return "CartItemRequestDTO [productId=" + productId + ", quantity=" + quantity + "]";
    }
}
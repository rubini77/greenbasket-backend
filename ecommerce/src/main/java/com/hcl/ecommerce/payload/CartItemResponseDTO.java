package com.hcl.ecommerce.payload;

/**
 * Data Transfer Object for cart item responses.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class CartItemResponseDTO {
    private Long cartItemId;
    private ProductResponseDTO product;
    private Integer quantity;
    private double discount;
    private double specialProductPrice;
    
    public CartItemResponseDTO() {
    }
    
    public CartItemResponseDTO(Long cartItemId, ProductResponseDTO product, Integer quantity, 
                              double discount, double specialProductPrice) {
        this.cartItemId = cartItemId;
        this.product = product;
        this.quantity = quantity;
        this.discount = discount;
        this.specialProductPrice = specialProductPrice;
    }
    
    public Long getCartItemId() {
        return cartItemId;
    }
    
    public void setCartItemId(Long cartItemId) {
        this.cartItemId = cartItemId;
    }
    
    public ProductResponseDTO getProduct() {
        return product;
    }
    
    public void setProduct(ProductResponseDTO product) {
        this.product = product;
    }
    
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    
    public double getDiscount() {
        return discount;
    }
    
    public void setDiscount(double discount) {
        this.discount = discount;
    }
    
    public double getSpecialProductPrice() {
        return specialProductPrice;
    }
    
    public void setSpecialProductPrice(double specialProductPrice) {
        this.specialProductPrice = specialProductPrice;
    }
    
    @Override
    public String toString() {
        return "CartItemResponseDTO [cartItemId=" + cartItemId + ", product=" + product + 
               ", quantity=" + quantity + ", discount=" + discount + 
               ", specialProductPrice=" + specialProductPrice + "]";
    }
}
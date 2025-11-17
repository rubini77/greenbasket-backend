package com.hcl.ecommerce.payload;

/**
 * Data Transfer Object for order item requests.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class OrderItemRequestDTO {
    private Long productId;
    private Integer quantity;
    private double discount;
    private double orderedProductPrice;
    
    public OrderItemRequestDTO() {
    }
    
    public OrderItemRequestDTO(Long productId, Integer quantity, double discount, double orderedProductPrice) {
        this.productId = productId;
        this.quantity = quantity;
        this.discount = discount;
        this.orderedProductPrice = orderedProductPrice;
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
    
    public double getDiscount() {
        return discount;
    }
    
    public void setDiscount(double discount) {
        this.discount = discount;
    }
    
    public double getOrderedProductPrice() {
        return orderedProductPrice;
    }
    
    public void setOrderedProductPrice(double orderedProductPrice) {
        this.orderedProductPrice = orderedProductPrice;
    }
    
    @Override
    public String toString() {
        return "OrderItemRequestDTO [productId=" + productId + ", quantity=" + quantity + 
               ", discount=" + discount + ", orderedProductPrice=" + orderedProductPrice + "]";
    }
}
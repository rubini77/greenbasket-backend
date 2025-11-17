package com.hcl.ecommerce.payload;

/**
 * Data Transfer Object for order item responses.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class OrderItemResponseDTO {
    private Long orderItemId;
    private ProductResponseDTO product;
    private Integer quantity;
    private double discount;
    private double orderedProductPrice;
    
    public OrderItemResponseDTO() {
    }
    
    public OrderItemResponseDTO(Long orderItemId, ProductResponseDTO product, Integer quantity, 
                               double discount, double orderedProductPrice) {
        this.orderItemId = orderItemId;
        this.product = product;
        this.quantity = quantity;
        this.discount = discount;
        this.orderedProductPrice = orderedProductPrice;
    }
    
    public Long getOrderItemId() {
        return orderItemId;
    }
    
    public void setOrderItemId(Long orderItemId) {
        this.orderItemId = orderItemId;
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
    
    public double getOrderedProductPrice() {
        return orderedProductPrice;
    }
    
    public void setOrderedProductPrice(double orderedProductPrice) {
        this.orderedProductPrice = orderedProductPrice;
    }
    
    @Override
    public String toString() {
        return "OrderItemResponseDTO [orderItemId=" + orderItemId + ", product=" + product + 
               ", quantity=" + quantity + ", discount=" + discount + 
               ", orderedProductPrice=" + orderedProductPrice + "]";
    }
}
package com.hcl.ecommerce.payload;

import com.hcl.ecommerce.entity.Category;

/**
 * Data Transfer Object for product responses.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class ProductResponseDTO {
    private Long id;
    private Category category;
    private String productName;
    private String brandName;
    private Integer quantity;
    private double productPrice;
    private double discount;
    private double specialPrice;
    private String image;
    
    public ProductResponseDTO() {
    }
    
    public ProductResponseDTO(Long id, Category category, String productName, String brandName, 
                             Integer quantity, double productPrice, double discount, 
                             double specialPrice, String image) {
        this.id = id;
        this.category = category;
        this.productName = productName;
        this.brandName = brandName;
        this.quantity = quantity;
        this.productPrice = productPrice;
        this.discount = discount;
        this.specialPrice = specialPrice;
        this.image = image;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Category getCategory() {
        return category;
    }
    
    public void setCategory(Category category) {
        this.category = category;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public String getBrandName() {
        return brandName;
    }
    
    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }
    
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    
    public double getProductPrice() {
        return productPrice;
    }
    
    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }
    
    public double getDiscount() {
        return discount;
    }
    
    public void setDiscount(double discount) {
        this.discount = discount;
    }
    
    public double getSpecialPrice() {
        return specialPrice;
    }
    
    public void setSpecialPrice(double specialPrice) {
        this.specialPrice = specialPrice;
    }
    
    public String getImage() {
        return image;
    }
    
    public void setImage(String image) {
        this.image = image;
    }
    
    @Override
    public String toString() {
        return "ProductResponseDTO [id=" + id + ", category=" + category + ", productName=" + productName + 
               ", brandName=" + brandName + ", quantity=" + quantity + ", productPrice=" + productPrice + 
               ", discount=" + discount + ", specialPrice=" + specialPrice + ", image=" + image + "]";
    }
}
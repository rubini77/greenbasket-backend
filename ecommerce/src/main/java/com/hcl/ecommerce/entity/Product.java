package com.hcl.ecommerce.entity;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Represents a product entity in the e-commerce system.
 * This entity maps to the "products" table in the database and contains
 * product information including category, pricing, and inventory details.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Entity
@Table(name = "products")
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Category category;

    @NotBlank
    @Size(min = 3, message = "Product name must contain at least 3 characters")
    private String productName;

    private String brandName;
    private Integer quantity;
    private double price;
    private double discount;
    private double specialPrice;
    private String image;
    
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<CartItem> cartItems = new ArrayList<>();

    /**
     * Default constructor for JPA.
     */
    public Product() {
    }

    /**
     * Constructs a new Product with specified parameters.
     *
     * @param id the product ID
     * @param category the product category
     * @param productName the name of the product
     * @param brandName the brand name
     * @param quantity the available quantity
     * @param price the original price
     * @param discount the discount percentage
     * @param specialPrice the special/discounted price
     * @param image the product image URL
     * @param cartItems the list of cart items associated with this product
     */
    public Product(Long id, Category category, String productName, String brandName, 
                  Integer quantity, double price, double discount, double specialPrice, 
                  String image, List<CartItem> cartItems) {
        this.id = id;
        this.category = category;
        this.productName = productName;
        this.brandName = brandName;
        this.quantity = quantity;
        this.price = price;
        this.discount = discount;
        this.specialPrice = specialPrice;
        this.image = image;
        this.cartItems = cartItems;
    }

    /**
     * Gets the product ID.
     *
     * @return the product ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the product ID.
     *
     * @param id the product ID to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the product category.
     *
     * @return the product category
     */
    public Category getCategory() {
        return category;
    }

    /**
     * Sets the product category.
     *
     * @param category the category to set
     */
    public void setCategory(Category category) {
        this.category = category;
    }

    /**
     * Gets the product name.
     *
     * @return the product name
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Sets the product name.
     *
     * @param productName the product name to set
     */
    public void setProductName(String productName) {
        this.productName = productName;
    }

    /**
     * Gets the brand name.
     *
     * @return the brand name
     */
    public String getBrandName() {
        return brandName;
    }

    /**
     * Sets the brand name.
     *
     * @param brandName the brand name to set
     */
    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    /**
     * Gets the available quantity.
     *
     * @return the available quantity
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Sets the available quantity.
     *
     * @param quantity the quantity to set
     */
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets the original price.
     *
     * @return the original price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the original price.
     *
     * @param price the price to set
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Gets the discount percentage.
     *
     * @return the discount percentage
     */
    public double getDiscount() {
        return discount;
    }

    /**
     * Sets the discount percentage.
     *
     * @param discount the discount to set
     */
    public void setDiscount(double discount) {
        this.discount = discount;
    }

    /**
     * Gets the special price.
     *
     * @return the special price
     */
    public double getSpecialPrice() {
        return specialPrice;
    }

    /**
     * Sets the special price.
     *
     * @param specialPrice the special price to set
     */
    public void setSpecialPrice(double specialPrice) {
        this.specialPrice = specialPrice;
    }

    /**
     * Gets the product image URL.
     *
     * @return the product image URL
     */
    public String getImage() {
        return image;
    }

    /**
     * Sets the product image URL.
     *
     * @param image the image URL to set
     */
    public void setImage(String image) {
        this.image = image;
    }

    /**
     * Gets the list of cart items associated with this product.
     *
     * @return the list of cart items
     */
    public List<CartItem> getCartItems() {
        return cartItems;
    }

    /**
     * Sets the list of cart items associated with this product.
     *
     * @param cartItems the list of cart items to set
     */
    public void setCartItems(List<CartItem> cartItems) {
        this.cartItems = cartItems;
    }

    /**
     * Returns a string representation of the product.
     *
     * @return string representation of this product
     */
    @Override
    public String toString() {
        return "Product [id=" + id + ", category=" + category + ", productName=" + productName + ", brandName="
                + brandName + ", quantity=" + quantity + ", price=" + price + ", discount=" + discount
                + ", specialPrice=" + specialPrice + ", image=" + image + ", cartItems=" + cartItems + "]";
    }
}
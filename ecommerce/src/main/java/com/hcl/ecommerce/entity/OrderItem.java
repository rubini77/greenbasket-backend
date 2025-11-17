package com.hcl.ecommerce.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Represents an item within an order in the e-commerce system.
 * This entity maps to the "order_items" table in the database.
 * 
 * @author Rubini
 * @version 1.0
 */
@Entity
@Table(name = "order_items")
public class OrderItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderItemId;

    @ManyToOne
    @JoinColumn(name = "orderId")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "productId")
    private Product product;

    private Integer quantity;
    private double discount;
    private double orderedProductPrice;

    /**
     * Default constructor for JPA.
     */
    public OrderItem() {
    }

    /**
     * Constructs a new OrderItem with specified parameters.
     *
     * @param orderItemId the unique identifier for this order item
     * @param order the order associated with this item
     * @param product the product associated with this item
     * @param quantity the quantity of the product ordered
     * @param discount the discount applied to this item
     * @param orderedProductPrice the price of the product at time of order
     */
    public OrderItem(Long orderItemId, Order order, Product product, Integer quantity, 
                    double discount, double orderedProductPrice) {
        this.orderItemId = orderItemId;
        this.order = order;
        this.product = product;
        this.quantity = quantity;
        this.discount = discount;
        this.orderedProductPrice = orderedProductPrice;
    }

    /**
     * Gets the order item ID.
     *
     * @return the order item ID
     */
    public Long getOrderItemId() {
        return orderItemId;
    }

    /**
     * Sets the order item ID.
     *
     * @param orderItemId the order item ID to set
     */
    public void setOrderItemId(Long orderItemId) {
        this.orderItemId = orderItemId;
    }

    /**
     * Gets the order associated with this item.
     *
     * @return the order
     */
    public Order getOrder() {
        return order;
    }

    /**
     * Sets the order associated with this item.
     *
     * @param order the order to set
     */
    public void setOrder(Order order) {
        this.order = order;
    }

    /**
     * Gets the product associated with this item.
     *
     * @return the product
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Sets the product associated with this item.
     *
     * @param product the product to set
     */
    public void setProduct(Product product) {
        this.product = product;
    }

    /**
     * Gets the quantity of the product ordered.
     *
     * @return the quantity
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of the product ordered.
     *
     * @param quantity the quantity to set
     */
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets the discount applied to this item.
     *
     * @return the discount amount
     */
    public double getDiscount() {
        return discount;
    }

    /**
     * Sets the discount applied to this item.
     *
     * @param discount the discount to set
     */
    public void setDiscount(double discount) {
        this.discount = discount;
    }

    /**
     * Gets the price of the product at the time of order.
     *
     * @return the ordered product price
     */
    public double getOrderedProductPrice() {
        return orderedProductPrice;
    }

    /**
     * Sets the price of the product at the time of order.
     *
     * @param orderedProductPrice the ordered product price to set
     */
    public void setOrderedProductPrice(double orderedProductPrice) {
        this.orderedProductPrice = orderedProductPrice;
    }

    /**
     * Returns a string representation of the order item.
     *
     * @return string representation of this order item
     */
    @Override
    public String toString() {
        return "OrderItem [orderItemId=" + orderItemId + ", order=" + order + ", product=" + product + ", quantity="
                + quantity + ", discount=" + discount + ", orderedProductPrice=" + orderedProductPrice + "]";
    }
}
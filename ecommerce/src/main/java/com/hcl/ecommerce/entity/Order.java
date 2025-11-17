
package com.hcl.ecommerce.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;

/**
 * Represents an order in the e-commerce application.
 * Contains order details, associated items, and payment information.
 */
@Entity
@Table(name = "orders")
public class Order {

   
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    /**
     * Email address of the customer placing the order.
     */
    @Column(nullable = false)
    @Email
    private String email;

    /**
     * Date when the order was placed.
     */
    private LocalDate orderDate;

    /**
     * Total amount for the order.
     */
    private Double totalAmount;

    /**
     * Current status of the order.
     */
    private String orderStatus;

    /**
     * Delivery address for the order.
     */
    private String address;

    /**
     * List of items included in the order.
     */
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    @Fetch(FetchMode.JOIN)
    private List<OrderItem> orderItems = new ArrayList<>();

    /**
     * Payment details associated with the order.
     */
    @OneToOne
    @JoinColumn(name = "payment_id")
    private Payment payment;

    /**
     * Default constructor.
     */
    public Order() {
        super();
    }

    /**
     * Parameterized constructor to initialize all fields.
     *
     * @param orderId     the order ID
     * @param email       the customer's email
     * @param orderDate   the date of the order
     * @param totalAmount the total amount
     * @param orderStatus the status of the order
     * @param address     the delivery address
     * @param orderItems  the list of order items
     * @param payment     the payment details
     */
    public Order(Long orderId, @Email String email, LocalDate orderDate, Double totalAmount, String orderStatus,
                 String address, List<OrderItem> orderItems, Payment payment) {
        super();
        this.orderId = orderId;
        this.email = email;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.address = address;
        this.orderItems = orderItems;
        this.payment = payment;
    }

    /**
     * Gets the order ID.
     *
     * @return the order ID
     */
    public Long getOrderId() {
        return orderId;
    }

    /**
     * Sets the order ID.
     *
     * @param orderId the order ID
     */
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    /**
     * Gets the customer's email.
     *
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the customer's email.
     *
     * @param email the email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the order date.
     *
     * @return the order date
     */
    public LocalDate getOrderDate() {
        return orderDate;
    }

    /**
     * Sets the order date.
     *
     * @param orderDate the order date
     */
    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    /**
     * Gets the total amount.
     *
     * @return the total amount
     */
    public Double getTotalAmount() {
        return totalAmount;
    }

    /**
     * Sets the total amount.
     *
     * @param totalAmount the total amount
     */
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    /**
     * Gets the order status.
     *
     * @return the order status
     */
    public String getOrderStatus() {
        return orderStatus;
    }

    /**
     * Sets the order status.
     *
     * @param orderStatus the order status
     */
    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    /**
     * Gets the delivery address.
     *
     * @return the address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the delivery address.
     *
     * @param address the address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the list of order items.
     *
     * @return the order items
     */
    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    /**
     * Sets the list of order items.
     *
     * @param orderItems the order items
     */
    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    /**
     * Gets the payment details.
     *
     * @return the payment
     */
    public Payment getPayment() {
        return payment;
    }

    /**
     * Sets the payment details.
     *
     * @param payment the payment
     */
    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    /**
     * Returns a string representation of the order.
     *
     * @return string representation of the order
     */
    @Override
    public String toString() {
        return "Order [orderId=" + orderId + ", email=" + email + ", orderDate=" + orderDate + ", totalAmount="
                + totalAmount + ", orderStatus=" + orderStatus + ", address=" + address + ", orderItems=" + orderItems
                + ", payment=" + payment + "]";
    }
}

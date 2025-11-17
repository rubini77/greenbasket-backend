package com.hcl.ecommerce.payload;

import java.time.LocalDate;
import java.util.List;

/**
 * Data Transfer Object for order responses.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class OrderResponseDTO {
    private Long orderId;
    private String email;
    private List<OrderItemResponseDTO> orderItems;
    private LocalDate orderDate;
    private PaymentDTO payment;
    private Double totalAmount;
    private String orderStatus;
    private String address;
    
    public OrderResponseDTO() {
    }
    
    public OrderResponseDTO(Long orderId, String email, List<OrderItemResponseDTO> orderItems, 
                           LocalDate orderDate, PaymentDTO payment, Double totalAmount, 
                           String orderStatus, String address) {
        this.orderId = orderId;
        this.email = email;
        this.orderItems = orderItems;
        this.orderDate = orderDate;
        this.payment = payment;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.address = address;
    }
    
    public Long getOrderId() {
        return orderId;
    }
    
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public List<OrderItemResponseDTO> getOrderItems() {
        return orderItems;
    }
    
    public void setOrderItems(List<OrderItemResponseDTO> orderItems) {
        this.orderItems = orderItems;
    }
    
    public LocalDate getOrderDate() {
        return orderDate;
    }
    
    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }
    
    public PaymentDTO getPayment() {
        return payment;
    }
    
    public void setPayment(PaymentDTO payment) {
        this.payment = payment;
    }
    
    public Double getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public String getOrderStatus() {
        return orderStatus;
    }
    
    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    @Override
    public String toString() {
        return "OrderResponseDTO [orderId=" + orderId + ", email=" + email + ", orderItems=" + orderItems + 
               ", orderDate=" + orderDate + ", payment=" + payment + ", totalAmount=" + totalAmount + 
               ", orderStatus=" + orderStatus + ", address=" + address + "]";
    }
}
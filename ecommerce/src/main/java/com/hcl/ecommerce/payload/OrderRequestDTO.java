package com.hcl.ecommerce.payload;

/**
 * Data Transfer Object for order requests.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class OrderRequestDTO {
    private String address;
    private PaymentDTO payment;
    
    public OrderRequestDTO() {
    }
    
    public OrderRequestDTO(String address, PaymentDTO payment) {
        this.address = address;
        this.payment = payment;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public PaymentDTO getPayment() {
        return payment;
    }
    
    public void setPayment(PaymentDTO payment) {
        this.payment = payment;
    }
    
    @Override
    public String toString() {
        return "OrderRequestDTO [address=" + address + ", payment=" + payment + "]";
    }
}
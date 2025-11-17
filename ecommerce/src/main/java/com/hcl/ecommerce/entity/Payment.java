package com.hcl.ecommerce.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Column;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;

/**
 * Represents a payment entity in the e-commerce system.
 * This entity maps to the "payments" table in the database and handles
 * payment information including method, amount, status, and gateway details.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    @OneToOne(mappedBy = "payment")
    private Order order;

    @NotBlank
    @Size(min = 1)
    private String paymentMethod;

    private String paymentIntentId;
    private Double amount;
    private String currency;
    private String status;
    private String description;
    private String customerEmail;
    private String customerName;
    private String paymentGateway;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", updatable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "UTC")
    private Date createdAt;

    /**
     * Default constructor for JPA.
     */
    public Payment() {
    }

    /**
     * Automatically sets the creation timestamp before persisting the entity.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = new Date();
    }

    /**
     * Gets the payment ID.
     *
     * @return the payment ID
     */
    public Long getPaymentId() {
        return paymentId;
    }

    /**
     * Sets the payment ID.
     *
     * @param paymentId the payment ID to set
     */
    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    /**
     * Gets the order associated with this payment.
     *
     * @return the associated order
     */
    public Order getOrder() {
        return order;
    }

    /**
     * Sets the order associated with this payment.
     *
     * @param order the order to set
     */
    public void setOrder(Order order) {
        this.order = order;
    }

    /**
     * Gets the payment method.
     *
     * @return the payment method
     */
    public String getPaymentMethod() {
        return paymentMethod;
    }

    /**
     * Sets the payment method.
     *
     * @param paymentMethod the payment method to set
     */
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    /**
     * Gets the payment intent ID (e.g., Stripe PaymentIntent id).
     *
     * @return the payment intent ID
     */
    public String getPaymentIntentId() {
        return paymentIntentId;
    }

    /**
     * Sets the payment intent ID.
     *
     * @param paymentIntentId the payment intent ID to set
     */
    public void setPaymentIntentId(String paymentIntentId) {
        this.paymentIntentId = paymentIntentId;
    }

    /**
     * Gets the payment amount.
     *
     * @return the payment amount
     */
    public Double getAmount() {
        return amount;
    }

    /**
     * Sets the payment amount.
     *
     * @param amount the amount to set
     */
    public void setAmount(Double amount) {
        this.amount = amount;
    }

    /**
     * Gets the currency code.
     *
     * @return the currency code
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * Sets the currency code.
     *
     * @param currency the currency to set
     */
    public void setCurrency(String currency) {
        this.currency = currency;
    }

    /**
     * Gets the payment status.
     *
     * @return the payment status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the payment status.
     *
     * @param status the status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Gets the payment description.
     *
     * @return the payment description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the payment description.
     *
     * @param description the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the customer email.
     *
     * @return the customer email
     */
    public String getCustomerEmail() {
        return customerEmail;
    }

    /**
     * Sets the customer email.
     *
     * @param customerEmail the customer email to set
     */
    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    /**
     * Gets the customer name.
     *
     * @return the customer name
     */
    public String getCustomerName() {
        return customerName;
    }

    /**
     * Sets the customer name.
     *
     * @param customerName the customer name to set
     */
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    /**
     * Gets the payment gateway.
     *
     * @return the payment gateway
     */
    public String getPaymentGateway() {
        return paymentGateway;
    }

    /**
     * Sets the payment gateway.
     *
     * @param paymentGateway the payment gateway to set
     */
    public void setPaymentGateway(String paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    /**
     * Gets the creation timestamp.
     *
     * @return the creation timestamp
     */
    public Date getCreatedAt() {
        return createdAt;
    }

    /**
     * Sets the creation timestamp.
     *
     * @param createdAt the creation timestamp to set
     */
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * Returns a string representation of the payment.
     *
     * @return string representation of this payment
     */
    @Override
    public String toString() {
        return "Payment [paymentId=" + paymentId + ", paymentMethod=" + paymentMethod + ", paymentIntentId="
                + paymentIntentId + ", amount=" + amount + ", currency=" + currency + ", status=" + status
                + ", description=" + description + ", customerEmail=" + customerEmail + ", customerName=" + customerName
                + ", paymentGateway=" + paymentGateway + ", createdAt=" + createdAt + "]";
    }
}
package com.hcl.ecommerce.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hcl.ecommerce.entity.Payment;

/**
 * Repository interface for Payment entity operations.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    
    Optional<Payment> findByPaymentIntentId(String paymentIntentId);
}
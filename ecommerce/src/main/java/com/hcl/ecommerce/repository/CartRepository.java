package com.hcl.ecommerce.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.hcl.ecommerce.entity.Cart;

/**
 * Repository interface for Cart entity operations.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    
    @Query("SELECT c FROM Cart c WHERE c.user.email = ?1")
    Cart findByEmail(String email);
    
    @Query("SELECT c FROM Cart c WHERE c.user.userId = ?1")
    Optional<Cart> findByUserId(Long userId);
}
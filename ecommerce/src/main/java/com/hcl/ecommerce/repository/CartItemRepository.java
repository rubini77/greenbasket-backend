package com.hcl.ecommerce.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.hcl.ecommerce.entity.CartItem;

/**
 * Repository interface for CartItem entity operations.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    
    List<CartItem> findByCartId(Long cartId);
    
    @Query("SELECT ci FROM CartItem ci WHERE ci.cart.id = :cartId AND ci.product.id = :productId")
    CartItem findCartItemByCartIdAndProductId(@Param("cartId") Long cartId, @Param("productId") Long productId);
}
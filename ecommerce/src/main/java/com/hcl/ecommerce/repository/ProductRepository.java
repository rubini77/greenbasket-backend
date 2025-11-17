package com.hcl.ecommerce.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hcl.ecommerce.entity.Product;

/**
 * Repository interface for Product entity operations.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    boolean existsByProductName(String productName);
    
    List<Product> findByProductNameContainingIgnoreCase(String keyword);
}
package com.hcl.ecommerce.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hcl.ecommerce.entity.Order;

/**
 * Repository interface for Order entity operations.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByEmailOrderByOrderDateDesc(String email);
    
    List<Order> findAllByOrderByOrderDateDesc();
    
    List<Order> findByOrderStatusOrderByOrderDateDesc(String orderStatus);
    
    List<Order> findByEmail(String email);
}
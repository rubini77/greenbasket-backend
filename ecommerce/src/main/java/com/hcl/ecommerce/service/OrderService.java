package com.hcl.ecommerce.service;

import java.util.List;
import com.hcl.ecommerce.payload.OrderResponseDTO;
import com.hcl.ecommerce.payload.PaymentDTO;
import jakarta.transaction.Transactional;

/**
 * Service interface for order operations including placement, retrieval,
 * status updates, and cancellation.
 * 
 * @author Rubini S
 * @version 1.0
 */
public interface OrderService {
    
    @Transactional
    OrderResponseDTO placeOrder(Long userId, String address, PaymentDTO paymentRequest);
    
    List<OrderResponseDTO> getOrdersByEmail(String email);
 
    List<OrderResponseDTO> getAllOrders();
    
    OrderResponseDTO getOrderById(Long orderId);
    
    OrderResponseDTO updateOrderStatus(Long orderId, String newStatus);
    
    OrderResponseDTO cancelOrder(Long orderId);
    
    List<OrderResponseDTO> getOrdersByUserId(Long userId);
}
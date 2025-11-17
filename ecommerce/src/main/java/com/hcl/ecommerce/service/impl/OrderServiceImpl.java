package com.hcl.ecommerce.service.impl;

import com.hcl.ecommerce.client.StockClient;
import com.hcl.ecommerce.entity.*;
import com.hcl.ecommerce.exception.APIException;
import com.hcl.ecommerce.exception.ResourceNotFoundException;
import com.hcl.ecommerce.payload.OrderResponseDTO;
import com.hcl.ecommerce.payload.PaymentDTO;
import com.hcl.ecommerce.repository.*;
import com.hcl.ecommerce.service.OrderService;
import com.hcl.ecommerce.util.OrderConverter;
import com.hcl.ecommerce.util.OrderItemConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for order operations including placement, retrieval,
 * status updates, and cancellation of orders.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private PaymentRepository paymentRepository;
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderConverter orderConverter;

    @Autowired
    private OrderItemConverter orderItemConverter;
    
    @Autowired
	private CartRepository cartRepository;
    
    @Autowired
	private CartItemRepository cartItemRepository;
    
    @Autowired
	private StockClient stockClient;

    /**
     * Places a new order for the specified user with payment details.
     * 
     * @param userId the ID of the user placing the order
     * @param address the delivery address for the order
     * @param paymentRequest the payment details for the order
     * @return the created order response DTO
     * @throws ResourceNotFoundException if user or cart is not found
     * @throws APIException if cart is empty or insufficient stock
     */
    @Override
    public OrderResponseDTO placeOrder(Long userId, String address, PaymentDTO paymentRequest) {
        User user = userRepository.findById(userId)
                 .orElseThrow(() -> new ResourceNotFoundException("User", "userId", userId));
        Cart cart = cartRepository.findByUserId(userId)
                 .orElseThrow(() -> new ResourceNotFoundException("Cart", "userId", userId));

        List<CartItem> cartItems = new ArrayList<>(cart.getCartItems());
        if (cartItems.isEmpty()) {
            throw new APIException("Cart is empty!");
        }

        Order order = new Order();
        order.setEmail(user.getEmail());
        order.setAddress(address);
        order.setOrderDate(LocalDate.now());
        order.setTotalAmount(cart.getTotalPrice());
        order.setOrderStatus("PENDING");

        Payment payment = new Payment();
        payment.setPaymentMethod(paymentRequest.getPaymentMethod());
        payment.setPaymentIntentId(paymentRequest.getPaymentIntentId());
        payment.setAmount(cart.getTotalPrice());
        payment.setStatus(paymentRequest.getStatus() != null ? paymentRequest.getStatus() : "PENDING");
        payment.setDescription(paymentRequest.getDescription());
        payment.setCustomerEmail(user.getEmail());
        payment.setCustomerName(paymentRequest.getCustomerName());
        payment.setPaymentGateway(paymentRequest.getPaymentGateway());
        payment.setCreatedAt(new java.util.Date());

        payment.setOrder(order);
        order.setPayment(payment);

        Order savedOrder = orderRepository.save(order);
        Payment savedPayment = paymentRepository.save(payment);
        order.setPayment(savedPayment);
        savedOrder = orderRepository.save(order);

        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setDiscount(cartItem.getDiscount());
            orderItem.setOrderedProductPrice(cartItem.getProductPrice());
            orderItem.setOrder(savedOrder);
            orderItems.add(orderItem);

            Product product = cartItem.getProduct();
            int newQuantity = product.getQuantity() - cartItem.getQuantity();
            int randomStockValue = 0;
            if (newQuantity < 0) {
//            	int oldQty = cartItem.getQuantity();
            	double unitPrice = cartItem.getProductPrice();
//        		int diff = newQuantity - oldQty;
        		
            	randomStockValue = stockClient.generateRandomStockValue(newQuantity);
				product.setQuantity(randomStockValue);
				productRepository.save(product);
				
				cartItem.setQuantity(newQuantity);
				cartItemRepository.save(cartItem);
//				cart.setTotalPrice(cart.getTotalPrice() + (diff * unitPrice));
//                throw new APIException("Insufficient stock for product: " + product.getProductName());
            }
            product.setQuantity(Math.abs(newQuantity - randomStockValue));
            productRepository.save(product);
        }

        orderItems = orderItemRepository.saveAll(orderItems);

        cart.getCartItems().clear();
        cart.setTotalPrice(0.0);
        cartRepository.save(cart);

        OrderResponseDTO orderResponse = orderConverter.convertToResponseDto(savedOrder);
        orderItems.forEach(item -> 
            orderResponse.getOrderItems().add(orderItemConverter.convertToResponseDto(item))
        );
        
        return orderResponse;
    }

    /**
     * Retrieves all orders for a specific user by user ID.
     * 
     * @param userId the ID of the user
     * @return list of order response DTOs for the user
     * @throws ResourceNotFoundException if user is not found
     */
    @Override
    public List<OrderResponseDTO> getOrdersByUserId(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "userId", userId));
        return getOrdersByEmail(user.getEmail());
    }
    
    /**
     * Retrieves all orders for a specific email address.
     * 
     * @param email the email address to search for
     * @return list of order response DTOs for the email
     */
    @Override
    public List<OrderResponseDTO> getOrdersByEmail(String email) {
        List<Order> orders = orderRepository.findByEmailOrderByOrderDateDesc(email);
        return orders.stream()
                .map(order -> {
                    OrderResponseDTO dto = orderConverter.convertToResponseDto(order);
                    List<OrderItem> orderItems = orderItemRepository.findByOrder(order);
                    orderItems.forEach(item -> 
                        dto.getOrderItems().add(orderItemConverter.convertToResponseDto(item))
                    );
                    return dto;
                })
                .collect(Collectors.toList());
    }

    /**
     * Retrieves all orders in the system, sorted by order date descending.
     * 
     * @return list of all order response DTOs
     */
    @Override
    public List<OrderResponseDTO> getAllOrders() {
        List<Order> orders = orderRepository.findAllByOrderByOrderDateDesc();
        return orders.stream()
                .map(order -> {
                    OrderResponseDTO dto = orderConverter.convertToResponseDto(order);
                    List<OrderItem> orderItems = orderItemRepository.findByOrder(order);
                    orderItems.forEach(item -> 
                        dto.getOrderItems().add(orderItemConverter.convertToResponseDto(item))
                    );
                    return dto;
                })
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a specific order by its ID.
     * 
     * @param orderId the ID of the order to retrieve
     * @return the order response DTO
     * @throws ResourceNotFoundException if order is not found
     */
    @Override
    public OrderResponseDTO getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "orderId", orderId));
        
        OrderResponseDTO dto = orderConverter.convertToResponseDto(order);
        List<OrderItem> orderItems = orderItemRepository.findByOrder(order);
        orderItems.forEach(item -> 
            dto.getOrderItems().add(orderItemConverter.convertToResponseDto(item))
        );
        
        return dto;
    }

    /**
     * Updates the status of a specific order.
     * 
     * @param orderId the ID of the order to update
     * @param newStatus the new status to set
     * @return the updated order response DTO
     * @throws ResourceNotFoundException if order is not found
     * @throws APIException if the new status is invalid
     */
    @Override
    public OrderResponseDTO updateOrderStatus(Long orderId, String newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "orderId", orderId));
        
        List<String> validStatuses = Arrays.asList("PENDING", "CONFIRMED", "PROCESSING", "SHIPPED", "DELIVERED", "CANCELLED");
        if (!validStatuses.contains(newStatus.toUpperCase())) {
            throw new APIException("Invalid order status: " + newStatus);
        }
        
        order.setOrderStatus(newStatus.toUpperCase());
        Order updatedOrder = orderRepository.save(order);
        
        OrderResponseDTO dto = orderConverter.convertToResponseDto(updatedOrder);
        List<OrderItem> orderItems = orderItemRepository.findByOrder(updatedOrder);
        orderItems.forEach(item -> 
            dto.getOrderItems().add(orderItemConverter.convertToResponseDto(item))
        );
        
        return dto;
    }

    /**
     * Cancels a specific order if it's in a cancellable state.
     * 
     * @param orderId the ID of the order to cancel
     * @return the cancelled order response DTO
     * @throws ResourceNotFoundException if order is not found
     * @throws APIException if order cannot be cancelled in current status
     */
    @Override
    public OrderResponseDTO cancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "orderId", orderId));
        
        if (!Arrays.asList("PENDING", "CONFIRMED").contains(order.getOrderStatus())) {
            throw new APIException("Order cannot be cancelled in current status: " + order.getOrderStatus());
        }
        
        order.setOrderStatus("CANCELLED");
        Order cancelledOrder = orderRepository.save(order);
        
        OrderResponseDTO dto = orderConverter.convertToResponseDto(cancelledOrder);
        List<OrderItem> orderItems = orderItemRepository.findByOrder(cancelledOrder);
        orderItems.forEach(item -> 
            dto.getOrderItems().add(orderItemConverter.convertToResponseDto(item))
        );
        
        return dto;
    }
}
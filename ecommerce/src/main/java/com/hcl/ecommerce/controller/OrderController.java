
package com.hcl.ecommerce.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

import com.hcl.ecommerce.entity.Order;
import com.hcl.ecommerce.entity.User;
import com.hcl.ecommerce.exception.ResourceNotFoundException;
import com.hcl.ecommerce.payload.OrderItemResponseDTO;
import com.hcl.ecommerce.payload.OrderRequestDTO;
import com.hcl.ecommerce.payload.OrderResponseDTO;
import com.hcl.ecommerce.payload.PaymentDTO;
import com.hcl.ecommerce.repository.OrderRepository;
import com.hcl.ecommerce.repository.UserRepository;
import com.hcl.ecommerce.service.OrderService;
import com.hcl.ecommerce.util.OrderItemConverter;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * REST controller for order-related endpoints.
 * <p>
 * Handles placing orders, retrieving user/admin orders, updating order status, cancelling orders,
 * and processing payments via Stripe or C	ash on Delivery.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemConverter orderItemConverter;

    @Value("${stripe.api.key}")
    private String stripeApiKey;

    /**
     * Places an order for the specified user.
     *
     * @param userId the user ID
     * @param orderRequest the order request payload
     * @return the created order response DTO
     */
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/public/order/{userId}")
    public ResponseEntity<OrderResponseDTO> orderProducts(@PathVariable Long userId, @RequestBody OrderRequestDTO orderRequest) {
        OrderResponseDTO orderResponse = orderService.placeOrder(userId, orderRequest.getAddress(),
                orderRequest.getPayment());
        return new ResponseEntity<OrderResponseDTO>(orderResponse, HttpStatus.CREATED);
    }

    /**
     * Retrieves all orders for the authenticated user.
     *
     * @param authentication the authentication object
     * @return a list of order response DTOs
     */
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/public/orders/user")
    public ResponseEntity<List<OrderResponseDTO>> getUserOrders(Authentication authentication) {
        String username = authentication.getName();
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        List<OrderResponseDTO> userOrders = orderService.getOrdersByUserId(user.getUserId());
        return ResponseEntity.ok(userOrders);
    }

    /**
     * Retrieves all orders (admin only).
     *
     * @return a list of all order response DTOs
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/public/orders/all")
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders() {
        List<OrderResponseDTO> allOrders = orderService.getAllOrders();
        return ResponseEntity.ok(allOrders);
    }

    /**
     * Retrieves an order by its ID.
     *
     * @param orderId the order ID
     * @return the order response DTO
     */
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/public/orders/{orderId}")
    public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable Long orderId) {
        OrderResponseDTO order = orderService.getOrderById(orderId);
        return ResponseEntity.ok(order);
    }

    /**
     * Updates the status of an order (admin only).
     *
     * @param orderId the order ID
     * @param statusUpdate map containing the new status
     * @return the updated order response DTO
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/public/orders/{orderId}/status")
    public ResponseEntity<OrderResponseDTO> updateOrderStatus(@PathVariable Long orderId, @RequestBody Map<String, String> statusUpdate) {
        String newStatus = statusUpdate.get("status");
        OrderResponseDTO updatedOrder = orderService.updateOrderStatus(orderId, newStatus);
        return ResponseEntity.ok(updatedOrder);
    }

    /**
     * Cancels an order for the authenticated user.
     *
     * @param orderId the order ID
     * @return the cancelled order response DTO
     */
    @PreAuthorize("hasRole('USER')")
    @PutMapping("/public/orders/{orderId}/cancel")
    public ResponseEntity<OrderResponseDTO> cancelOrder(@PathVariable Long orderId) {
        OrderResponseDTO cancelledOrder = orderService.cancelOrder(orderId);
        return ResponseEntity.ok(cancelledOrder);
    }

    /**
     * Places an order with payment processing (Stripe or COD).
     *
     * @param paymentMethod the payment method ("CARD" or "COD")
     * @param orderRequest the order request payload
     * @param authentication the authentication object
     * @return a map containing order and payment details
     * @throws StripeException if Stripe payment fails
     */
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/public/order-with-payment/{paymentMethod}")
    public ResponseEntity<?> orderWithPayment(
            @PathVariable String paymentMethod,
            @RequestBody OrderRequestDTO orderRequest,
            Authentication authentication) throws StripeException {

        String username = authentication.getName();
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        logger.info("💳 Payment method: {}", paymentMethod);

        String paymentIntentId = null;
        String status = "PENDING";

        if (paymentMethod.equals("CARD")) {
            double originalAmount = orderRequest.getPayment().getAmount();
            double minimumAmount = 45.00;
            double finalAmount = Math.max(originalAmount, minimumAmount);

            if (originalAmount < minimumAmount) {
                logger.warn("⚠️ Amount too small: ₹{}, using minimum: ₹{}", originalAmount, minimumAmount);
            }

            Stripe.apiKey = stripeApiKey;

            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                .setAmount((long) (finalAmount * 100))
                .setCurrency("inr")
                .setDescription("Test order payment")
                .setAutomaticPaymentMethods(
                    PaymentIntentCreateParams.AutomaticPaymentMethods.builder()
                        .setEnabled(true)
                        .build()
                )
                .build();

            PaymentIntent paymentIntent = PaymentIntent.create(params);
            paymentIntentId = paymentIntent.getId();
            status = paymentIntent.getStatus();

            logger.info("✅ Created REAL Stripe PaymentIntent: {}", paymentIntentId);
            logger.info("💰 Amount: ₹{} | Status: {}", finalAmount, status);
        } else {
            paymentIntentId = "cod_" + System.currentTimeMillis();
            status = "PENDING";
        }

        PaymentDTO paymentDTO = new PaymentDTO();
        paymentDTO.setPaymentMethod(paymentMethod);
        paymentDTO.setPaymentGateway(paymentMethod.equals("CARD") ? "Stripe" : "COD");
        paymentDTO.setPaymentIntentId(paymentIntentId);
        paymentDTO.setStatus(status);
        paymentDTO.setDescription(paymentMethod.equals("CARD") ? "Stripe test payment" : "Cash on Delivery");
        paymentDTO.setAmount(orderRequest.getPayment().getAmount());
        paymentDTO.setCustomerEmail(user.getEmail());
        paymentDTO.setCustomerName(user.getUserName());

        OrderResponseDTO orderResponse = orderService.placeOrder(
                user.getUserId(),
                orderRequest.getAddress(),
                paymentDTO
        );

        return ResponseEntity.ok(Map.of(
            "order", orderResponse,
            "paymentMethod", paymentMethod,
            "paymentIntentId", paymentIntentId,
            "stripeStatus", status
        ));
    }

    /**
     * Retrieves all order items for the authenticated user.
     *
     * @param authentication the authentication object
     * @return a list of order item response DTOs
     */
    @GetMapping("/public/order-items/user")
    public ResponseEntity<List<OrderItemResponseDTO>> getUserOrderItems(Authentication authentication) {
        String username = authentication.getName();
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        List<Order> userOrders = orderRepository.findByEmail(user.getEmail());

        List<OrderItemResponseDTO> orderItems = userOrders.stream()
            .flatMap(order -> order.getOrderItems().stream())
            .map(orderItemConverter::convertToResponseDto)
            .collect(Collectors.toList());

        return ResponseEntity.ok(orderItems);
    }
}

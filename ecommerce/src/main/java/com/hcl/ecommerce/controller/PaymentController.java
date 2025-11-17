
package com.hcl.ecommerce.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hcl.ecommerce.payload.PaymentDTO;
import com.hcl.ecommerce.payload.StripePaymentDTO;
import com.hcl.ecommerce.service.StripePaymentService;
import com.stripe.exception.StripeException;

/**
 * REST controller for payment-related endpoints.
 * <p>
 * Handles retrieving all payments, creating Stripe PaymentIntents, and creating Stripe checkout sessions.
 */
@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private StripePaymentService stripePaymentService;

    /**
     * Retrieves all payments (admin only).
     *
     * @return a list of all payments
     */
    @GetMapping("/admin/all")
    public ResponseEntity<?> getAllPayments() {
        return ResponseEntity.ok(stripePaymentService.getAllPayments());
    }

    /**
     * Creates a Stripe PaymentIntent for the specified order and returns payment details.
     *
     * @param orderId the order ID
     * @param stripePaymentDto the Stripe payment request payload
     * @return payment DTO with Stripe payment details
     */
    @PostMapping("/stripe/create/{orderId}")
    public ResponseEntity<?> createStripePayment(@PathVariable Long orderId,
                                                 @RequestBody StripePaymentDTO stripePaymentDto) {
        try {
            PaymentDTO paymentDTO = stripePaymentService.createStripePayment(stripePaymentDto, orderId);
            return ResponseEntity.ok(paymentDTO);
        } catch (StripeException e) {
            return ResponseEntity.status(500).body("Stripe error: " + e.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(500).body("Error: " + ex.getMessage());
        }
    }

    /**
     * Creates a Stripe checkout session for the specified order and returns the checkout URL.
     *
     * @param orderId the order ID
     * @param stripePaymentDto the Stripe payment request payload
     * @return a map containing the checkout session URL
     */
    @PostMapping("/stripe/create-checkout-session/{orderId}")
    public ResponseEntity<?> createCheckoutSession(@PathVariable Long orderId,
                                                   @RequestBody StripePaymentDTO stripePaymentDto) {
        try {
            String checkoutUrl = stripePaymentService.createCheckoutSession(stripePaymentDto, orderId);
            return ResponseEntity.ok(Map.of("url", checkoutUrl));
        } catch (Exception ex) {
            return ResponseEntity.status(500).body("Error: " + ex.getMessage());
        }
    }
}

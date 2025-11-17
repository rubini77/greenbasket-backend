package com.hcl.ecommerce.service;

import java.util.List;
import com.hcl.ecommerce.payload.PaymentDTO;
import com.hcl.ecommerce.payload.StripePaymentDTO;
import com.stripe.exception.StripeException;

/**
 * Service interface for Stripe payment operations including payment creation,
 * intent management, and checkout session handling.
 * 
 * @author Rubini S
 * @version 1.0
 */
public interface StripePaymentService {

    List<PaymentDTO> getAllPayments();

    PaymentDTO createStripePayment(StripePaymentDTO stripePaymentDto, Long orderId) throws StripeException;

    com.stripe.model.PaymentIntent createPaymentIntent(StripePaymentDTO stripePaymentDto) throws StripeException;

    String createCheckoutSession(StripePaymentDTO dto, Long orderId) throws StripeException;
}
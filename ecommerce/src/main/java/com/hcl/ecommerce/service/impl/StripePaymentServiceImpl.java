package com.hcl.ecommerce.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.hcl.ecommerce.entity.Order;
import com.hcl.ecommerce.entity.Payment;
import com.hcl.ecommerce.exception.ResourceNotFoundException;
import com.hcl.ecommerce.payload.PaymentDTO;
import com.hcl.ecommerce.payload.StripePaymentDTO;
import com.hcl.ecommerce.repository.OrderRepository;
import com.hcl.ecommerce.repository.PaymentRepository;
import com.hcl.ecommerce.service.StripePaymentService;
import com.stripe.exception.StripeException;
import com.stripe.model.Customer;
import com.stripe.model.CustomerSearchResult;
import com.stripe.model.PaymentIntent;
import com.stripe.model.checkout.Session;
import com.stripe.param.CustomerCreateParams;
import com.stripe.param.CustomerSearchParams;
import com.stripe.param.PaymentIntentCreateParams;
import com.stripe.param.checkout.SessionCreateParams;
import com.stripe.Stripe;

/**
 * Service implementation for Stripe payment operations including payment intent creation,
 * checkout session management, and payment processing.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Service
public class StripePaymentServiceImpl implements StripePaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository ordersRepository;
    private final ModelMapper modelMapper;

    @Value("${stripe.api.key}")
    private String stripeApiKey;

    /**
     * Constructor for dependency injection.
     * 
     * @param paymentRepository the payment repository
     * @param ordersRepository the order repository
     * @param modelMapper the model mapper for object conversion
     */
    public StripePaymentServiceImpl(PaymentRepository paymentRepository, OrderRepository ordersRepository,
            ModelMapper modelMapper) {
        this.paymentRepository = paymentRepository;
        this.ordersRepository = ordersRepository;
        this.modelMapper = modelMapper;
    }

    /**
     * Retrieves all payments from the system.
     * 
     * @return list of all payment DTOs
     */
    @Override
    public List<PaymentDTO> getAllPayments() {
        return paymentRepository.findAll().stream().map(payment -> modelMapper.map(payment, PaymentDTO.class))
                .collect(Collectors.toList());
    }

    /**
     * Creates a Stripe payment for the specified order.
     * 
     * @param stripePaymentDto the Stripe payment details
     * @param orderId the ID of the order to process payment for
     * @return the created payment DTO
     * @throws StripeException if Stripe API operations fail
     * @throws ResourceNotFoundException if order is not found
     */
    @Override
    public PaymentDTO createStripePayment(StripePaymentDTO stripePaymentDto, Long orderId) throws StripeException {
        Stripe.apiKey = stripeApiKey;

        PaymentIntent paymentIntent = createPaymentIntent(stripePaymentDto);

        Order order = ordersRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "orderId", orderId));

        Payment payment = new Payment();
        payment.setPaymentIntentId(paymentIntent.getId());
        payment.setAmount(stripePaymentDto.getAmount() / 100.0);
        payment.setCurrency(stripePaymentDto.getCurrency());
        payment.setStatus(paymentIntent.getStatus());
        payment.setDescription(paymentIntent.getDescription());
        payment.setCustomerEmail(stripePaymentDto.getEmail());
        payment.setCustomerName(stripePaymentDto.getName());
        payment.setPaymentGateway("Stripe");
        payment.setPaymentMethod("card");
        payment.setOrder(order);

        paymentRepository.save(payment);
        order.setPayment(payment);
        ordersRepository.save(order);

        PaymentDTO dto = new PaymentDTO();
        dto.setPaymentId(payment.getPaymentId());
        dto.setOrderId(order.getOrderId());
        dto.setPaymentMethod(payment.getPaymentMethod());
        dto.setPaymentIntentId(payment.getPaymentIntentId());
        dto.setPaymentGateway(payment.getPaymentGateway());
        dto.setPgResponseMessage(payment.getStatus());
        dto.setStatus(payment.getStatus());
        dto.setDescription(payment.getDescription());
        dto.setAmount(payment.getAmount());
        dto.setCurrency(payment.getCurrency());
        dto.setCustomerEmail(payment.getCustomerEmail());
        dto.setCustomerName(payment.getCustomerName());

        return dto;
    }

    /**
     * Creates a Stripe PaymentIntent for the specified payment details.
     * 
     * @param stripePaymentDto the Stripe payment details
     * @return the created PaymentIntent
     * @throws StripeException if Stripe API operations fail
     */
    @Override
    public PaymentIntent createPaymentIntent(StripePaymentDTO stripePaymentDto) throws StripeException {
        Customer customer;
        CustomerSearchParams searchParams = CustomerSearchParams.builder()
                .setQuery("email:'" + stripePaymentDto.getEmail() + "'").build();
        CustomerSearchResult customers = Customer.search(searchParams);

        if (customers.getData().isEmpty()) {
            CustomerCreateParams customerParams = CustomerCreateParams.builder().setEmail(stripePaymentDto.getEmail())
                    .setName(stripePaymentDto.getName()).build();
            customer = Customer.create(customerParams);
        } else {
            customer = customers.getData().get(0);
        }

        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder().setAmount(stripePaymentDto.getAmount())
                .setCurrency(stripePaymentDto.getCurrency()).setCustomer(customer.getId())
                .setDescription(stripePaymentDto.getDescription()).setAutomaticPaymentMethods(
                        PaymentIntentCreateParams.AutomaticPaymentMethods.builder().setEnabled(true).build())
                .build();

        return PaymentIntent.create(params);
    }

    /**
     * Creates a Stripe Checkout Session for the specified order.
     * 
     * @param dto the Stripe payment details
     * @param orderId the ID of the order
     * @return the checkout session URL
     * @throws StripeException if Stripe API operations fail
     */
    @Override
    public String createCheckoutSession(StripePaymentDTO dto, Long orderId) throws StripeException {
        Stripe.apiKey = stripeApiKey;

        long amountInCents = (long) (dto.getAmount() * 100);

        SessionCreateParams params = SessionCreateParams.builder()
            .setMode(SessionCreateParams.Mode.PAYMENT)
            .setSuccessUrl("http://localhost:3000/order-success?session_id={CHECKOUT_SESSION_ID}")
            .setCancelUrl("http://localhost:3000/payment-cancelled")
            .addLineItem(
                SessionCreateParams.LineItem.builder()
                    .setQuantity(1L)
                    .setPriceData(
                        SessionCreateParams.LineItem.PriceData.builder()
                            .setCurrency("INR")
                            .setUnitAmount(amountInCents)
                            .setProductData(
                                SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                    .setName("Order #" + orderId)
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
            .build();

        Session session = Session.create(params);
        return session.getUrl();
    }
}
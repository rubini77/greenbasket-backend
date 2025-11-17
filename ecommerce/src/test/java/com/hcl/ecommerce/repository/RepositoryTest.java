package com.hcl.ecommerce.repository;



import com.hcl.ecommerce.entity.*;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;



import java.util.List;

import java.util.Optional;



import static org.junit.jupiter.api.Assertions.*;



@DataJpaTest

class RepositoryTest {



  @Autowired

  private TestEntityManager entityManager;



  @Autowired

  private CartItemRepository cartItemRepository;



  @Autowired

  private CartRepository cartRepository;



  @Autowired

  private OrderItemRepository orderItemRepository;



  @Autowired

  private OrderRepository orderRepository;



  @Autowired

  private PaymentRepository paymentRepository;



  @Autowired

  private ProductRepository productRepository;



  @Autowired

  private UserRepository userRepository;



  @Test

  void testCartItemRepository() {

    // Create and save test entities

    User user = new User();

    user.setUserName("testuser");

    user.setEmail("test@email.com");

    user.setPassword("password");

    user = entityManager.persistAndFlush(user);



    Cart cart = new Cart();

    cart.setUser(user);

    cart = entityManager.persistAndFlush(cart);



    Product product = new Product();

    product.setProductName("Test Product");

    product.setPrice(100.0);

    product = entityManager.persistAndFlush(product);



    CartItem cartItem = new CartItem();

    cartItem.setCart(cart);

    cartItem.setProduct(product);

    cartItem.setQuantity(2);

    cartItem.setProductPrice(100.0);

    cartItem.setDiscount(10.0);

    cartItem = entityManager.persistAndFlush(cartItem);



    // Test findByCartId

    List<CartItem> cartItems = cartItemRepository.findByCartId(cart.getId());

    assertFalse(cartItems.isEmpty());

    assertEquals(1, cartItems.size());



    // FIXED: Check the parameter order in your actual repository method

    // If the method signature is: findCartItemByProductIdAndCartId(Long productId, Long cartId)

    CartItem foundCartItem = cartItemRepository.findCartItemByCartIdAndProductId(product.getId(), cart.getId());

    assertNotNull(foundCartItem);

    assertEquals(2, foundCartItem.getQuantity());

  }



  @Test

  void testCartRepository() {

    // Create and save test user

    User user = new User();

    user.setUserName("testuser");

    user.setEmail("test@email.com");

    user.setPassword("password");

    user = entityManager.persistAndFlush(user);



    Cart cart = new Cart();

    cart.setUser(user);

    cart = entityManager.persistAndFlush(cart);



    // Test findByEmail

    Cart foundCart = cartRepository.findByEmail("test@email.com");

    assertNotNull(foundCart);

    assertEquals(user.getUserId(), foundCart.getUser().getUserId());



    // Test findByUserId

    Optional<Cart> foundCartByUserId = cartRepository.findByUserId(user.getUserId());

    assertTrue(foundCartByUserId.isPresent());

    assertEquals(cart.getId(), foundCartByUserId.get().getId());

  }



  @Test

  void testOrderItemRepository() {

    // Create and save test order

    Order order = new Order();

    order.setEmail("test@email.com");

    order.setOrderStatus("PENDING");

    order = entityManager.persistAndFlush(order);



    Product product = new Product();

    product.setProductName("Test Product");

    product = entityManager.persistAndFlush(product);



    OrderItem orderItem = new OrderItem();

    orderItem.setOrder(order);

    orderItem.setProduct(product);

    orderItem.setQuantity(2);

    orderItem.setOrderedProductPrice(100.0);

    orderItem.setDiscount(10.0);

    orderItem = entityManager.persistAndFlush(orderItem);



    // Test findByOrder

    List<OrderItem> orderItems = orderItemRepository.findByOrder(order);

    assertFalse(orderItems.isEmpty());

    assertEquals(1, orderItems.size());



    // Test findByOrderEmail

    List<OrderItem> orderItemsByEmail = orderItemRepository.findByOrderEmail("test@email.com");

    assertFalse(orderItemsByEmail.isEmpty());

  }



  @Test

  void testOrderRepository() {

    // Create and save test orders

    Order order1 = new Order();

    order1.setEmail("test@email.com");

    order1.setOrderStatus("PENDING");

    order1 = entityManager.persistAndFlush(order1);



    Order order2 = new Order();

    order2.setEmail("test@email.com");

    order2.setOrderStatus("COMPLETED");

    order2 = entityManager.persistAndFlush(order2);



    // Test findByEmailOrderByOrderDateDesc

    List<Order> orders = orderRepository.findByEmailOrderByOrderDateDesc("test@email.com");

    assertFalse(orders.isEmpty());



    // Test findAllByOrderByOrderDateDesc

    List<Order> allOrders = orderRepository.findAllByOrderByOrderDateDesc();

    assertFalse(allOrders.isEmpty());



    // Test findByOrderStatusOrderByOrderDateDesc

    List<Order> pendingOrders = orderRepository.findByOrderStatusOrderByOrderDateDesc("PENDING");

    assertFalse(pendingOrders.isEmpty());



    // Test findByEmail

    List<Order> ordersByEmail = orderRepository.findByEmail("test@email.com");

    assertFalse(ordersByEmail.isEmpty());

  }



  @Test

  void testPaymentRepository() {

    // Create and save test payment

    Payment payment = new Payment();

    payment.setPaymentIntentId("pi_123");

    payment.setPaymentMethod("CARD");

    payment.setStatus("SUCCESS");

    payment = entityManager.persistAndFlush(payment);



    // Test findByPaymentIntentId

    Optional<Payment> foundPayment = paymentRepository.findByPaymentIntentId("pi_123");

    assertTrue(foundPayment.isPresent());

    assertEquals("SUCCESS", foundPayment.get().getStatus());

  }



  @Test

  void testProductRepository() {

    // Create and save test product

    Product product = new Product();

    product.setProductName("Test Product");

    product.setPrice(100.0);

    product = entityManager.persistAndFlush(product);



    // Test existsByProductName

    boolean exists = productRepository.existsByProductName("Test Product");

    assertTrue(exists);



    // Test findByProductNameContainingIgnoreCase

    List<Product> products = productRepository.findByProductNameContainingIgnoreCase("test");

    assertFalse(products.isEmpty());

    assertEquals("Test Product", products.get(0).getProductName());

  }



  @Test

  void testUserRepository() {

    // Create and save test user

    User user = new User();

    user.setUserName("testuser");

    user.setEmail("test@email.com");

    user.setPassword("password");

    user = entityManager.persistAndFlush(user);



    // Test findByUserName

    Optional<User> foundUser = userRepository.findByUserName("testuser");

    assertTrue(foundUser.isPresent());

    assertEquals("test@email.com", foundUser.get().getEmail());



    // Test findByEmail

    Optional<User> foundUserByEmail = userRepository.findByEmail("test@email.com");

    assertTrue(foundUserByEmail.isPresent());

    assertEquals("testuser", foundUserByEmail.get().getUserName());



    // Test existsByUserName

    boolean userNameExists = userRepository.existsByUserName("testuser");

    assertTrue(userNameExists);



    // Test existsByEmail

    boolean emailExists = userRepository.existsByEmail("test@email.com");

    assertTrue(emailExists);

  }

}
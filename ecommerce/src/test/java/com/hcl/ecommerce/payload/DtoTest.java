package com.hcl.ecommerce.payload;



import com.hcl.ecommerce.entity.AppRole;

import com.hcl.ecommerce.entity.Category;

import org.junit.jupiter.api.Test;



import java.util.Date;

import java.util.HashMap;

import java.util.HashSet;

import java.util.Map;

import java.util.Set;



import static org.junit.jupiter.api.Assertions.*;



class DtoTest {



  @Test

  void testCartItemRequestDTO() {

    CartItemRequestDTO dto = new CartItemRequestDTO();

    dto.setProductId(1L);

    dto.setQuantity(2);

     

    assertEquals(1L, dto.getProductId());

    assertEquals(2, dto.getQuantity());

  }



  @Test

  void testCartItemResponseDTO() {

    ProductResponseDTO product = new ProductResponseDTO();

    product.setId(1L);

    product.setProductName("Test Product");

     

    CartItemResponseDTO dto = new CartItemResponseDTO();

    dto.setCartItemId(1L);

    dto.setProduct(product);

    dto.setQuantity(3);

    dto.setDiscount(10.0);

    dto.setSpecialProductPrice(90.0);

     

    assertEquals(1L, dto.getCartItemId());

    assertEquals(product, dto.getProduct());

    assertEquals(3, dto.getQuantity());

    assertEquals(10.0, dto.getDiscount());

    assertEquals(90.0, dto.getSpecialProductPrice());

  }



  @Test

  void testCartRequestDTO() {

    CartRequestDTO dto = new CartRequestDTO();

    dto.setUserId(1L);

     

    assertEquals(1L, dto.getUserId());

  }



  @Test

  void testCartResponseDTO() {

    UserResponseDTO user = new UserResponseDTO();

    user.setUserId(1L);

    user.setUserName("testuser");

     

    CartItemResponseDTO cartItem = new CartItemResponseDTO();

    cartItem.setCartItemId(1L);

     

    CartResponseDTO dto = new CartResponseDTO();

    dto.setId(1L);

    dto.setUser(user);

    dto.setCartItems(java.util.List.of(cartItem));

    dto.setTotalPrice(150.0);

     

    assertEquals(1L, dto.getId());

    assertEquals(user, dto.getUser());

    assertEquals(1, dto.getCartItems().size());

    assertEquals(150.0, dto.getTotalPrice());

  }



  @Test

  void testLoginRequestDTO() {

    LoginRequestDTO dto = new LoginRequestDTO();

    dto.setUsername("testuser");

    dto.setPassword("password");

     

    assertEquals("testuser", dto.getUsername());

    assertEquals("password", dto.getPassword());

  }



  @Test

  void testLoginResponseDTO() {

    LoginResponseDTO dto = new LoginResponseDTO();

    dto.setId(1L);

    dto.setUsername("testuser");

    dto.setRoles(java.util.List.of("ROLE_USER"));

    dto.setCookie("test-cookie");

    dto.setJwtToken("jwt-token");

     

    assertEquals(1L, dto.getId());

    assertEquals("testuser", dto.getUsername());

    assertEquals(java.util.List.of("ROLE_USER"), dto.getRoles());

    assertEquals("test-cookie", dto.getCookie());

    assertEquals("jwt-token", dto.getJwtToken());

  }



  @Test

  void testOrderItemRequestDTO() {

    OrderItemRequestDTO dto = new OrderItemRequestDTO();

    dto.setProductId(1L);

    dto.setQuantity(2);

    dto.setDiscount(5.0);

    dto.setOrderedProductPrice(95.0);

     

    assertEquals(1L, dto.getProductId());

    assertEquals(2, dto.getQuantity());

    assertEquals(5.0, dto.getDiscount());

    assertEquals(95.0, dto.getOrderedProductPrice());

  }



  @Test

  void testOrderItemResponseDTO() {

    ProductResponseDTO product = new ProductResponseDTO();

    product.setId(1L);

    product.setProductName("Test Product");

     

    OrderItemResponseDTO dto = new OrderItemResponseDTO();

    dto.setOrderItemId(1L);

    dto.setProduct(product);

    dto.setQuantity(3);

    dto.setDiscount(7.5);

    dto.setOrderedProductPrice(92.5);

     

    assertEquals(1L, dto.getOrderItemId());

    assertEquals(product, dto.getProduct());

    assertEquals(3, dto.getQuantity());

    assertEquals(7.5, dto.getDiscount());

    assertEquals(92.5, dto.getOrderedProductPrice());

  }



  @Test

  void testOrderRequestDTO() {

    PaymentDTO payment = new PaymentDTO();

    payment.setPaymentId(1L);

    payment.setAmount(100.0);

     

    OrderRequestDTO dto = new OrderRequestDTO();

    dto.setAddress("Test Address");

    dto.setPayment(payment);

     

    assertEquals("Test Address", dto.getAddress());

    assertEquals(payment, dto.getPayment());

  }



  @Test

  void testOrderResponseDTO() {

    OrderItemResponseDTO orderItem = new OrderItemResponseDTO();

    orderItem.setOrderItemId(1L);

     

    PaymentDTO payment = new PaymentDTO();

    payment.setPaymentId(1L);

     

    OrderResponseDTO dto = new OrderResponseDTO();

    dto.setOrderId(1L);

    dto.setEmail("test@email.com");

    dto.setOrderItems(java.util.List.of(orderItem));

    dto.setOrderDate(java.time.LocalDate.now());

    dto.setPayment(payment);

    dto.setTotalAmount(200.0);

    dto.setOrderStatus("PENDING");

    dto.setAddress("Test Address");

     

    assertEquals(1L, dto.getOrderId());

    assertEquals("test@email.com", dto.getEmail());

    assertEquals(1, dto.getOrderItems().size());

    assertNotNull(dto.getOrderDate());

    assertEquals(payment, dto.getPayment());

    assertEquals(200.0, dto.getTotalAmount());

    assertEquals("PENDING", dto.getOrderStatus());

    assertEquals("Test Address", dto.getAddress());

  }



  @Test

  void testPaymentDTO() {

    PaymentDTO dto = new PaymentDTO();

    dto.setPaymentId(1L);

    dto.setPaymentMethod("CARD");

    dto.setPaymentIntentId("pi_123");

    dto.setPaymentGateway("STRIPE");

    dto.setPgResponseMessage("Success");

    dto.setStatus("SUCCESS");

    dto.setDescription("Test Payment");

    dto.setAmount(100.0);

    dto.setCurrency("USD");

    dto.setCustomerName("Test Customer");

    dto.setCustomerEmail("test@email.com");

    dto.setOrderId(1L);

    dto.setCreatedAt(new Date());

    dto.setClientSecret("cs_test_123");

     

    assertEquals(1L, dto.getPaymentId());

    assertEquals("CARD", dto.getPaymentMethod());

    assertEquals("pi_123", dto.getPaymentIntentId());

    assertEquals("STRIPE", dto.getPaymentGateway());

    assertEquals("Success", dto.getPgResponseMessage());

    assertEquals("SUCCESS", dto.getStatus());

    assertEquals("Test Payment", dto.getDescription());

    assertEquals(100.0, dto.getAmount());

    assertEquals("USD", dto.getCurrency());

    assertEquals("Test Customer", dto.getCustomerName());

    assertEquals("test@email.com", dto.getCustomerEmail());

    assertEquals(1L, dto.getOrderId());

    assertNotNull(dto.getCreatedAt());

    assertEquals("cs_test_123", dto.getClientSecret());

  }



  @Test

  void testProductRequestDTO() {

    ProductRequestDTO dto = new ProductRequestDTO();

    dto.setCategory(Category.FRUITS);

    dto.setProductName("Test Product");

    dto.setBrandName("Test Brand");

    dto.setQuantity(10);

    dto.setPrice(100.0);

    dto.setDiscount(10.0);

    dto.setSpecialPrice(90.0);

    dto.setImage("test.jpg");

     

    assertEquals(Category.FRUITS, dto.getCategory());

    assertEquals("Test Product", dto.getProductName());

    assertEquals("Test Brand", dto.getBrandName());

    assertEquals(10, dto.getQuantity());

    assertEquals(100.0, dto.getPrice());

    assertEquals(10.0, dto.getDiscount());

    assertEquals(90.0, dto.getSpecialPrice());

    assertEquals("test.jpg", dto.getImage());

  }



  @Test

  void testProductResponseDTO() {

    ProductResponseDTO dto = new ProductResponseDTO();

    dto.setId(1L);

    dto.setCategory(Category.VEGETABLES);

    dto.setProductName("Test Product");

    dto.setBrandName("Test Brand");

    dto.setQuantity(5);

    dto.setProductPrice(50.0);

    dto.setDiscount(5.0);

    dto.setSpecialPrice(45.0);

    dto.setImage("test.jpg");

     

    assertEquals(1L, dto.getId());

    assertEquals(Category.VEGETABLES, dto.getCategory());

    assertEquals("Test Product", dto.getProductName());

    assertEquals("Test Brand", dto.getBrandName());

    assertEquals(5, dto.getQuantity());

    assertEquals(50.0, dto.getProductPrice());

    assertEquals(5.0, dto.getDiscount());

    assertEquals(45.0, dto.getSpecialPrice());

    assertEquals("test.jpg", dto.getImage());

  }



  @Test

  void testRegisterRequestDTO() {

    Set<AppRole> roles = new HashSet<>();

    roles.add(AppRole.ROLE_ADMIN);

     

    RegisterRequestDTO dto = new RegisterRequestDTO();

    dto.setUserName("testuser");

    dto.setEmail("test@email.com");

    dto.setPassword("password");

    dto.setAddress("Test Address");

    dto.setRoles(roles);

     

    assertEquals("testuser", dto.getUserName());

    assertEquals("test@email.com", dto.getEmail());

    assertEquals("password", dto.getPassword());

    assertEquals("Test Address", dto.getAddress());

    assertEquals(roles, dto.getRoles());

  }



  @Test

  void testRegisterResponseDTO() {

    Set<AppRole> roles = new HashSet<>();

    roles.add(AppRole.ROLE_USER);

     

    RegisterResponseDTO dto = new RegisterResponseDTO();

    dto.setUserId(1L);

    dto.setUserName("testuser");

    dto.setEmail("test@email.com");

    dto.setAddress("Test Address");

    dto.setRoles(roles);

     

    assertEquals(1L, dto.getUserId());

    assertEquals("testuser", dto.getUserName());

    assertEquals("test@email.com", dto.getEmail());

    assertEquals("Test Address", dto.getAddress());

    assertEquals(roles, dto.getRoles());

  }



  @Test

  void testStripePaymentDTO() {

    Map<String, String> metadata = new HashMap<>();

    metadata.put("order_id", "123");

     

    StripePaymentDTO dto = new StripePaymentDTO();

    dto.setAmount(100L);

    dto.setCurrency("usd");

    dto.setEmail("test@email.com");

    dto.setName("Test Customer");

    dto.setAddress("Test Address");

    dto.setDescription("Test Payment");

    dto.setMetadata(metadata);

     

    assertEquals(100L, dto.getAmount());

    assertEquals("usd", dto.getCurrency());

    assertEquals("test@email.com", dto.getEmail());

    assertEquals("Test Customer", dto.getName());

    assertEquals("Test Address", dto.getAddress());

    assertEquals("Test Payment", dto.getDescription());

    assertEquals(metadata, dto.getMetadata());

  }



  @Test

  void testUserRequestDTO() {

    Set<AppRole> roles = new HashSet<>();

    roles.add(AppRole.ROLE_USER);

     

    UserRequestDTO dto = new UserRequestDTO();

    dto.setUserName("testuser");

    dto.setEmail("test@email.com");

    dto.setPassword("password");

    dto.setAddress("Test Address");

    dto.setRoles(roles);

     

    assertEquals("testuser", dto.getUserName());

    assertEquals("test@email.com", dto.getEmail());

    assertEquals("password", dto.getPassword());

    assertEquals("Test Address", dto.getAddress());

    assertEquals(roles, dto.getRoles());

  }



  @Test

  void testUserResponseDTO() {

    Set<AppRole> roles = new HashSet<>();

    roles.add(AppRole.ROLE_USER);

     

    UserResponseDTO dto = new UserResponseDTO();

    dto.setUserId(1L);

    dto.setUserName("testuser");

    dto.setEmail("test@email.com");

    dto.setAddress("Test Address");

    dto.setRoles(roles);

     

    assertEquals(1L, dto.getUserId());

    assertEquals("testuser", dto.getUserName());

    assertEquals("test@email.com", dto.getEmail());

    assertEquals("Test Address", dto.getAddress());

    assertEquals(roles, dto.getRoles());

  }

}
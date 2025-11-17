package com.hcl.ecommerce.util;



import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.test.context.TestPropertySource;



import com.hcl.ecommerce.entity.*;

import com.hcl.ecommerce.payload.*;



import java.time.LocalDate;

import java.util.*;



@SpringBootTest

@TestPropertySource(locations = "classpath:application-test.properties")

class ConverterTest {



  @Autowired

  private UserConverter userConverter;



  @Autowired

  private ProductConverter productConverter;



  @Autowired

  private CartConverter cartConverter;



  @Autowired

  private CartItemConverter cartItemConverter;



  @Autowired

  private OrderConverter orderConverter;



  @Autowired

  private OrderItemConverter orderItemConverter;



  @Autowired

  private PaymentConverter paymentConverter;



  private User user;

  private Product product;

  private Cart cart;

  private CartItem cartItem;

  private Order order;

  private OrderItem orderItem;

  private Payment payment;



  @BeforeEach

  void setUp() {

    // Setup User with enum roles

    user = new User();

    user.setUserId(1L);

    user.setUserName("testuser");

    user.setEmail("test@example.com");

    user.setPassword("password");

    user.setAddress("Test Address");

     

    Set<AppRole> roles = new HashSet<>();

    roles.add(AppRole.ROLE_USER);

    user.setRoles(roles);



    // Setup Product

    product = new Product();

    product.setId(1L);

    product.setProductName("Test Product");

    product.setBrandName("Test Brand");

    product.setCategory(Category.FRUITS);

    product.setPrice(100.0);

    product.setDiscount(10.0);

    product.setSpecialPrice(90.0);

    product.setQuantity(50);

    product.setImage("product.jpg");



    // Setup Cart

    cart = new Cart();

    cart.setId(1L);

    cart.setUser(user);

    cart.setTotalPrice(180.0);



    // Setup CartItem

    cartItem = new CartItem();

    cartItem.setCartItemId(1L);

    cartItem.setProduct(product);

    cartItem.setQuantity(2);

    cartItem.setDiscount(10.0);

    cartItem.setProductPrice(90.0);



    // Setup Order

    order = new Order();

    order.setOrderId(1L);

    order.setEmail("test@example.com");

    order.setOrderDate(LocalDate.now());

    order.setTotalAmount(180.0);

    order.setOrderStatus("PENDING");

    order.setAddress("Test Address");



    // Setup OrderItem

    orderItem = new OrderItem();

    orderItem.setOrderItemId(1L);

    orderItem.setProduct(product);

    orderItem.setQuantity(2);

    orderItem.setDiscount(10.0);

    orderItem.setOrderedProductPrice(90.0);



    // Setup Payment

    payment = new Payment();

    payment.setPaymentId(1L);

    payment.setPaymentMethod("CREDIT_CARD");

    payment.setAmount(180.0);

    payment.setCurrency("USD");

    payment.setStatus("SUCCESS");

    payment.setCustomerEmail("test@example.com");

    payment.setCustomerName("Test User");

  }



  // ProductConverter Tests

  @Test

  void testProductConverter_ConvertToResponseDto() {

    // When

    ProductResponseDTO actualResponse = productConverter.convertToResponseDto(product);



    // Then

    assertNotNull(actualResponse);

    assertEquals(product.getId(), actualResponse.getId());

    assertEquals(product.getCategory(), actualResponse.getCategory());

    assertEquals(product.getProductName(), actualResponse.getProductName());

    assertEquals(product.getBrandName(), actualResponse.getBrandName());

    assertEquals(product.getQuantity(), actualResponse.getQuantity());

    assertEquals(product.getPrice(), actualResponse.getProductPrice());

    assertEquals(product.getDiscount(), actualResponse.getDiscount());

    assertEquals(product.getSpecialPrice(), actualResponse.getSpecialPrice());

    assertEquals(product.getImage(), actualResponse.getImage());

  }



  @Test

  void testProductConverter_ConvertToEntity() {

    // Given

    ProductRequestDTO productRequest = new ProductRequestDTO(

      Category.FRUITS, "New Product", "New Brand", 

      100, 200.0, 15.0, 170.0, "new-image.jpg"

    );



    // When

    Product actualProduct = productConverter.convertToEntity(productRequest);



    // Then

    assertNotNull(actualProduct);

    // ModelMapper will handle the mapping

  }



  // UserConverter Tests

  @Test

  void testUserConverter_ConvertToResponseDto() {

    // When

    UserResponseDTO actualResponse = userConverter.convertToResponseDto(user);



    // Then

    assertNotNull(actualResponse);

  }



  @Test

  void testUserConverter_ConvertToEntityFromUserRequest() {

    // Given

    UserRequestDTO userRequest = new UserRequestDTO("newuser", "new@example.com", "password", "New Address", user.getRoles());



    // When

    User actualUser = userConverter.convertToEntity(userRequest);



    // Then

    assertNotNull(actualUser);

  }



  @Test

  void testUserConverter_ConvertToRegisterResponseDto() {

    // When

    RegisterResponseDTO actualResponse = userConverter.convertToRegisterResponseDto(user);



    // Then

    assertNotNull(actualResponse);

  }



  @Test

  void testUserConverter_ConvertToEntityFromRegisterRequest() {

    // Given

    RegisterRequestDTO registerRequest = new RegisterRequestDTO("newuser", "new@example.com", "password", "New Address", user.getRoles());



    // When

    User actualUser = userConverter.convertToEntity(registerRequest);



    // Then

    assertNotNull(actualUser);

  }



  // CartConverter Tests

  @Test

  void testCartConverter_ConvertToResponseDto() {

    // When

    CartResponseDTO actualResponse = cartConverter.convertToResponseDto(cart);



    // Then

    assertNotNull(actualResponse);

  }



  @Test

  void testCartConverter_ConvertToEntity() {

    // Given

    CartRequestDTO cartRequest = new CartRequestDTO(1L);



    // When

    Cart actualCart = cartConverter.convertToEntity(cartRequest);



    // Then

    assertNotNull(actualCart);

  }



  // CartItemConverter Tests

  @Test

  void testCartItemConverter_ConvertToResponseDto() {

    // When

    CartItemResponseDTO actualResponse = cartItemConverter.convertToResponseDto(cartItem);



    // Then

    assertNotNull(actualResponse);

    assertEquals(cartItem.getCartItemId(), actualResponse.getCartItemId());

    assertEquals(cartItem.getQuantity(), actualResponse.getQuantity());

    assertEquals(cartItem.getDiscount(), actualResponse.getDiscount());

    assertEquals(cartItem.getProductPrice(), actualResponse.getSpecialProductPrice());

    assertNotNull(actualResponse.getProduct());

  }



  @Test

  void testCartItemConverter_ConvertToEntity() {

    // Given

    CartItemRequestDTO cartItemRequest = new CartItemRequestDTO(1L, 2);



    // When

    CartItem actualCartItem = cartItemConverter.convertToEntity(cartItemRequest);



    // Then

    assertNotNull(actualCartItem);

  }



  // OrderConverter Tests

  @Test

  void testOrderConverter_ConvertToResponseDto() {

    // When

    OrderResponseDTO actualResponse = orderConverter.convertToResponseDto(order);



    // Then

    assertNotNull(actualResponse);

  }



  @Test

  void testOrderConverter_ConvertToEntity() {

    // Given

    PaymentDTO paymentDTO = new PaymentDTO();

    OrderRequestDTO orderRequest = new OrderRequestDTO("Test Address", paymentDTO);



    // When

    Order actualOrder = orderConverter.convertToEntity(orderRequest);



    // Then

    assertNotNull(actualOrder);

  }



  // OrderItemConverter Tests

  @Test

  void testOrderItemConverter_ConvertToResponseDto() {

    // When

    OrderItemResponseDTO actualResponse = orderItemConverter.convertToResponseDto(orderItem);



    // Then

    assertNotNull(actualResponse);

  }



  @Test

  void testOrderItemConverter_ConvertToEntity() {

    // Given

    OrderItemRequestDTO orderItemRequest = new OrderItemRequestDTO(1L, 2, 10.0, 90.0);



    // When

    OrderItem actualOrderItem = orderItemConverter.convertToEntity(orderItemRequest);



    // Then

    assertNotNull(actualOrderItem);

  }



  // PaymentConverter Tests

  @Test

  void testPaymentConverter_ConvertToResponseDto() {

    // When

    PaymentDTO actualResponse = paymentConverter.convertToResponseDto(payment);



    // Then

    assertNotNull(actualResponse);

  }



  @Test

  void testPaymentConverter_ConvertToEntity() {

    // Given

    PaymentDTO paymentRequest = new PaymentDTO();

    paymentRequest.setPaymentId(1L);

    paymentRequest.setAmount(180.0);

    paymentRequest.setStatus("PENDING");



    // When

    Payment actualPayment = paymentConverter.convertToEntity(paymentRequest);



    // Then

    assertNotNull(actualPayment);

  }



  // Edge Cases and Null Safety Tests

  @Test

  void testProductConverter_ConvertToResponseDto_WithNullProduct() {

    // When & Then

    assertThrows(NullPointerException.class, () -> {

      productConverter.convertToResponseDto(null);

    });

  }



  @Test

  void testAllConverters_ReturnNonNullObjects() {

    // Test that all converter methods return non-null objects when given valid input

    assertNotNull(userConverter.convertToResponseDto(user));

    assertNotNull(productConverter.convertToResponseDto(product));

    assertNotNull(cartConverter.convertToResponseDto(cart));

    assertNotNull(cartItemConverter.convertToResponseDto(cartItem));

    assertNotNull(orderConverter.convertToResponseDto(order));

    assertNotNull(orderItemConverter.convertToResponseDto(orderItem));

    assertNotNull(paymentConverter.convertToResponseDto(payment));

  }



  // Test data consistency for ProductConverter (manual mapping)

  @Test

  void testProductConverter_DataConsistency() {

    // When

    ProductResponseDTO response = productConverter.convertToResponseDto(product);



    // Then

    assertEquals(product.getId(), response.getId());

    assertEquals(product.getProductName(), response.getProductName());

    assertEquals(product.getBrandName(), response.getBrandName());

    assertEquals(product.getCategory(), response.getCategory());

    assertEquals(product.getPrice(), response.getProductPrice());

    assertEquals(product.getDiscount(), response.getDiscount());

    assertEquals(product.getSpecialPrice(), response.getSpecialPrice());

    assertEquals(product.getQuantity(), response.getQuantity());

    assertEquals(product.getImage(), response.getImage());

  }



  // Test data consistency for CartItemConverter (manual mapping)

  @Test

  void testCartItemConverter_DataConsistency() {

    // When

    CartItemResponseDTO response = cartItemConverter.convertToResponseDto(cartItem);



    // Then

    assertEquals(cartItem.getCartItemId(), response.getCartItemId());

    assertEquals(cartItem.getQuantity(), response.getQuantity());

    assertEquals(cartItem.getDiscount(), response.getDiscount());

    assertEquals(cartItem.getProductPrice(), response.getSpecialProductPrice());

    assertNotNull(response.getProduct());

  }



  // Additional tests for specific scenarios

  @Test

  void testProductConverter_WithZeroValues() {

    // Given

    Product zeroProduct = new Product();

    zeroProduct.setId(2L);

    zeroProduct.setProductName("Zero Product");

    zeroProduct.setBrandName("Zero Brand");

    zeroProduct.setCategory(Category.VEGETABLES);

    zeroProduct.setPrice(0.0);

    zeroProduct.setDiscount(0.0);

    zeroProduct.setSpecialPrice(0.0);

    zeroProduct.setQuantity(0);

    zeroProduct.setImage("zero.jpg");



    // When

    ProductResponseDTO response = productConverter.convertToResponseDto(zeroProduct);



    // Then

    assertNotNull(response);

    assertEquals(0.0, response.getProductPrice());

    assertEquals(0.0, response.getDiscount());

    assertEquals(0.0, response.getSpecialPrice());

    assertEquals(0, response.getQuantity());

    assertEquals(Category.VEGETABLES, response.getCategory());

  }



  @Test

  void testProductConverter_WithDifferentCategories() {

    // Test all category enums

    for (Category category : Category.values()) {

      Product categoryProduct = new Product();

      categoryProduct.setId(10L);

      categoryProduct.setCategory(category);

      categoryProduct.setProductName(category.name() + " Product");

      categoryProduct.setBrandName("Test Brand");

      categoryProduct.setPrice(50.0);

      categoryProduct.setQuantity(10);



      // When

      ProductResponseDTO response = productConverter.convertToResponseDto(categoryProduct);



      // Then

      assertNotNull(response);

      assertEquals(category, response.getCategory());

    }

  }

}
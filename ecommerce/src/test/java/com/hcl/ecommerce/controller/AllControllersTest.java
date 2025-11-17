package com.hcl.ecommerce.controller;



import com.fasterxml.jackson.databind.ObjectMapper;

import com.hcl.ecommerce.entity.AppRole;

import com.hcl.ecommerce.entity.Category;

import com.hcl.ecommerce.payload.*;

import com.hcl.ecommerce.service.*;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;

import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.MediaType;

import org.springframework.security.core.Authentication;

import org.springframework.test.web.servlet.MockMvc;

import org.springframework.test.web.servlet.setup.MockMvcBuilders;



import jakarta.servlet.http.HttpServletRequest;

import jakarta.servlet.http.HttpServletResponse;

import java.util.Arrays;

import java.util.List;

import java.util.Set;



import static org.mockito.ArgumentMatchers.*;

import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;



/**

 * Comprehensive test suite for all controllers with correct DTO field mappings

 */

@ExtendWith(MockitoExtension.class)

class AllControllersTest {



  private MockMvc mockMvc;

  private ObjectMapper objectMapper;



  // Service Mocks

  @Mock private AuthService authService;

  @Mock private ProductService productService;

  @Mock private StripePaymentService stripePaymentService;

  @Mock private OrderService orderService;

  @Mock private CartItemService cartItemService;

  @Mock private CartService cartService;

  @Mock private UserService userService;



  // Controller Instances

  @InjectMocks private AuthController authController;

  @InjectMocks private ProductController productController;

  @InjectMocks private PaymentController paymentController;

  @InjectMocks private OrderController orderController;

  @InjectMocks private CartItemController cartItemController;

  @InjectMocks private CartController cartController;

  @InjectMocks private UserController userController;



  @BeforeEach

  void setUp() {

    objectMapper = new ObjectMapper();

  }



  // ==================== AUTH CONTROLLER TESTS ====================

   

  @Test

  void authController_AuthenticateUser_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(authController).build();

     

    LoginRequestDTO loginRequest = new LoginRequestDTO();

    loginRequest.setUsername("testuser");

    loginRequest.setPassword("password");



    LoginResponseDTO loginResponse = new LoginResponseDTO();

    loginResponse.setUsername("testuser");

    loginResponse.setJwtToken("jwt-token");

    loginResponse.setRoles(Arrays.asList("ROLE_USER"));



    when(authService.login(any(LoginRequestDTO.class), any(HttpServletResponse.class)))

        .thenReturn(loginResponse);



    mockMvc.perform(post("/api/auth/signin")

        .contentType(MediaType.APPLICATION_JSON)

        .content(objectMapper.writeValueAsString(loginRequest)))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.username").value("testuser"))

        .andExpect(jsonPath("$.jwtToken").value("jwt-token"));

  }



  @Test

  void authController_RegisterUser_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(authController).build();

     

    RegisterRequestDTO registerRequest = new RegisterRequestDTO();

    registerRequest.setUserName("newuser");

    registerRequest.setPassword("password");

    registerRequest.setEmail("test@example.com");



    RegisterResponseDTO registerResponse = new RegisterResponseDTO();

    registerResponse.setUserId(1L);

    registerResponse.setUserName("newuser");

    registerResponse.setEmail("test@example.com");



    when(authService.register(any(RegisterRequestDTO.class))).thenReturn(registerResponse);



    mockMvc.perform(post("/api/auth/signup")

        .contentType(MediaType.APPLICATION_JSON)

        .content(objectMapper.writeValueAsString(registerRequest)))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.userId").value(1))

        .andExpect(jsonPath("$.userName").value("newuser"));

  }



  @Test

  void authController_GetCurrentUserName_Authenticated() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(authController).build();

     

    Authentication auth = mock(Authentication.class);

    when(auth.getName()).thenReturn("testuser");



    mockMvc.perform(get("/api/auth/username")

        .principal(auth))

        .andExpect(status().isOk())

        .andExpect(content().string("testuser"));

  }



  @Test

  void authController_GetCurrentUserName_NotAuthenticated() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(authController).build();

     

    mockMvc.perform(get("/api/auth/username"))

        .andExpect(status().isOk())

        .andExpect(content().string(""));

  }



  @Test

  void authController_GetUserDetails_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(authController).build();

     

    LoginResponseDTO userDetails = new LoginResponseDTO();

    userDetails.setUsername("testuser");

    userDetails.setRoles(Arrays.asList("ROLE_USER"));



    when(authService.getCurrentUserDetails(any(HttpServletRequest.class))).thenReturn(userDetails);



    mockMvc.perform(get("/api/auth/user"))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.username").value("testuser"));

  }



  @Test

  void authController_SignoutUser_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(authController).build();

     

    when(authService.logoutUser(any(HttpServletResponse.class))).thenReturn("Logged out successfully");



    mockMvc.perform(post("/api/auth/signout"))

        .andExpect(status().isOk())

        .andExpect(content().string("Logged out successfully"));

  }



  // ==================== PRODUCT CONTROLLER TESTS ====================



  @Test

  void productController_HelloMethod_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(productController).build();

     

    mockMvc.perform(get("/api/public/hello"))

        .andExpect(status().isOk())

        .andExpect(content().string("Hello World"));

  }



  @Test

  void productController_AddProduct_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(productController).build();

     

    ProductRequestDTO productRequest = new ProductRequestDTO();

    productRequest.setProductName("Test Product");

    productRequest.setPrice(100.0);

    productRequest.setCategory(Category.FRUITS);



    ProductResponseDTO productResponse = new ProductResponseDTO();

    productResponse.setId(1L);

    productResponse.setProductName("Test Product");

    productResponse.setProductPrice(100.0);



    when(productService.addProduct(any(ProductRequestDTO.class))).thenReturn(productResponse);



    mockMvc.perform(post("/api/admin/add-product")

        .contentType(MediaType.APPLICATION_JSON)

        .content(objectMapper.writeValueAsString(productRequest)))

        .andExpect(status().isCreated())

        .andExpect(jsonPath("$.id").value(1))

        .andExpect(jsonPath("$.productName").value("Test Product"));

  }



  @Test

  void productController_GetProductById_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(productController).build();

     

    ProductResponseDTO productResponse = new ProductResponseDTO();

    productResponse.setId(1L);

    productResponse.setProductName("Test Product");

    productResponse.setProductPrice(100.0);



    when(productService.getProductById(1L)).thenReturn(productResponse);



    mockMvc.perform(get("/api/public/get-product/{id}", 1L))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.id").value(1))

        .andExpect(jsonPath("$.productName").value("Test Product"));

  }



  @Test

  void productController_GetAllProducts_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(productController).build();

     

    ProductResponseDTO product1 = new ProductResponseDTO();

    product1.setId(1L);

    product1.setProductName("Product 1");

     

    ProductResponseDTO product2 = new ProductResponseDTO();

    product2.setId(2L);

    product2.setProductName("Product 2");

     

    List<ProductResponseDTO> products = Arrays.asList(product1, product2);



    when(productService.getAllProducts()).thenReturn(products);



    mockMvc.perform(get("/api/public/get-all-products"))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.length()").value(2))

        .andExpect(jsonPath("$[0].id").value(1))

        .andExpect(jsonPath("$[1].id").value(2));

  }



  @Test

  void productController_DeleteProduct_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(productController).build();

     

    doNothing().when(productService).deleteProduct(1L);



    mockMvc.perform(delete("/api/admin/delete-product/{id}", 1L))

        .andExpect(status().isNoContent());

  }



  // ==================== PAYMENT CONTROLLER TESTS ====================



  @Test

  void paymentController_GetAllPayments_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(paymentController).build();

     

    List<PaymentDTO> payments = Arrays.asList(new PaymentDTO(), new PaymentDTO());

    when(stripePaymentService.getAllPayments()).thenReturn(payments);



    mockMvc.perform(get("/api/payments/admin/all"))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.length()").value(2));

  }



  @Test

  void paymentController_CreateStripePayment_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(paymentController).build();

     

    StripePaymentDTO stripePaymentDto = new StripePaymentDTO();

    PaymentDTO paymentDTO = new PaymentDTO();

    paymentDTO.setPaymentIntentId("pi_123");



    when(stripePaymentService.createStripePayment(any(StripePaymentDTO.class), eq(1L)))

        .thenReturn(paymentDTO);



    mockMvc.perform(post("/api/payments/stripe/create/{orderId}", 1L)

        .contentType(MediaType.APPLICATION_JSON)

        .content(objectMapper.writeValueAsString(stripePaymentDto)))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.paymentIntentId").value("pi_123"));

  }



  @Test

  void paymentController_CreateCheckoutSession_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(paymentController).build();

     

    StripePaymentDTO stripePaymentDto = new StripePaymentDTO();

    when(stripePaymentService.createCheckoutSession(any(StripePaymentDTO.class), eq(1L)))

        .thenReturn("https://checkout.stripe.com/session_123");



    mockMvc.perform(post("/api/payments/stripe/create-checkout-session/{orderId}", 1L)

        .contentType(MediaType.APPLICATION_JSON)

        .content(objectMapper.writeValueAsString(stripePaymentDto)))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.url").value("https://checkout.stripe.com/session_123"));

  }



  // ==================== ORDER CONTROLLER TESTS ====================



  @Test

  void orderController_PlaceOrder_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(orderController).build();

     

    OrderRequestDTO orderRequest = new OrderRequestDTO();

    orderRequest.setAddress("Test Address");

     

    PaymentDTO paymentDTO = new PaymentDTO();

    paymentDTO.setPaymentMethod("CARD");

    orderRequest.setPayment(paymentDTO);



    OrderResponseDTO orderResponse = new OrderResponseDTO();

    orderResponse.setOrderId(1L);

    orderResponse.setTotalAmount(100.0);



    when(orderService.placeOrder(eq(1L), anyString(), any(PaymentDTO.class)))

        .thenReturn(orderResponse);



    mockMvc.perform(post("/api/public/order/{userId}", 1L)

        .contentType(MediaType.APPLICATION_JSON)

        .content(objectMapper.writeValueAsString(orderRequest)))

        .andExpect(status().isCreated())

        .andExpect(jsonPath("$.orderId").value(1))

        .andExpect(jsonPath("$.totalAmount").value(100.0));

  }



  @Test

  void orderController_GetOrderById_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(orderController).build();

     

    OrderResponseDTO orderResponse = new OrderResponseDTO();

    orderResponse.setOrderId(1L);

    orderResponse.setTotalAmount(150.0);



    when(orderService.getOrderById(1L)).thenReturn(orderResponse);



    mockMvc.perform(get("/api/public/orders/{orderId}", 1L))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.orderId").value(1))

        .andExpect(jsonPath("$.totalAmount").value(150.0));

  }



  @Test

  void orderController_UpdateOrderStatus_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(orderController).build();

     

    OrderResponseDTO updatedOrder = new OrderResponseDTO();

    updatedOrder.setOrderId(1L);

    updatedOrder.setOrderStatus("SHIPPED");



    when(orderService.updateOrderStatus(eq(1L), anyString())).thenReturn(updatedOrder);



    mockMvc.perform(put("/api/public/orders/{orderId}/status", 1L)

        .contentType(MediaType.APPLICATION_JSON)

        .content("{\"status\": \"SHIPPED\"}"))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.orderId").value(1))

        .andExpect(jsonPath("$.orderStatus").value("SHIPPED"));

  }



  @Test

  void orderController_CancelOrder_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(orderController).build();

     

    OrderResponseDTO cancelledOrder = new OrderResponseDTO();

    cancelledOrder.setOrderId(1L);

    cancelledOrder.setOrderStatus("CANCELLED");



    when(orderService.cancelOrder(1L)).thenReturn(cancelledOrder);



    mockMvc.perform(put("/api/public/orders/{orderId}/cancel", 1L))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.orderId").value(1))

        .andExpect(jsonPath("$.orderStatus").value("CANCELLED"));

  }



  // ==================== CART ITEM CONTROLLER TESTS ====================



  @Test

  void cartItemController_AddCartItem_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(cartItemController).build();

     

    CartItemRequestDTO cartItemRequest = new CartItemRequestDTO();

    cartItemRequest.setProductId(1L);

    cartItemRequest.setQuantity(2);



    CartItemResponseDTO cartItemResponse = new CartItemResponseDTO();

    cartItemResponse.setCartItemId(1L);

    cartItemResponse.setQuantity(2);



    when(cartItemService.addCartItem(eq(1L), any(CartItemRequestDTO.class)))

        .thenReturn(cartItemResponse);



    mockMvc.perform(post("/api/public/add-cart-item/{cartId}", 1L)

        .contentType(MediaType.APPLICATION_JSON)

        .content(objectMapper.writeValueAsString(cartItemRequest)))

        .andExpect(status().isCreated())

        .andExpect(jsonPath("$.cartItemId").value(1))

        .andExpect(jsonPath("$.quantity").value(2));

  }



  @Test

  void cartItemController_GetItemsByCart_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(cartItemController).build();

     

    CartItemResponseDTO item1 = new CartItemResponseDTO();

    item1.setCartItemId(1L);

    item1.setQuantity(2);

     

    CartItemResponseDTO item2 = new CartItemResponseDTO();

    item2.setCartItemId(2L);

    item2.setQuantity(3);

     

    List<CartItemResponseDTO> items = Arrays.asList(item1, item2);



    when(cartItemService.getItemsByCartId(1L)).thenReturn(items);



    mockMvc.perform(get("/api/public/get-cart-items/{cartId}", 1L))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.length()").value(2))

        .andExpect(jsonPath("$[0].cartItemId").value(1))

        .andExpect(jsonPath("$[1].cartItemId").value(2));

  }



  @Test

  void cartItemController_UpdateProductQuantity_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(cartItemController).build();

     

    CartResponseDTO cartResponse = new CartResponseDTO();

    cartResponse.setId(1L);

    cartResponse.setTotalPrice(300.0);



    when(cartItemService.updateProductQuantityInCart(eq(1L), eq(1L), eq(5)))

        .thenReturn(cartResponse);



    mockMvc.perform(put("/api/public/update-product-qty/{cartId}/product/{productId}/quantity", 1L, 1L)

        .param("quantity", "5"))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.id").value(1))

        .andExpect(jsonPath("$.totalPrice").value(300.0));

  }



  @Test

  void cartItemController_DeleteProductFromCart_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(cartItemController).build();

     

    when(cartItemService.deleteCartItem(1L, 1L)).thenReturn("Product deleted successfully");



    mockMvc.perform(delete("/api/public/delete-product/{cartId}/product/{productId}", 1L, 1L))

        .andExpect(status().isOk())

        .andExpect(content().string("Product deleted successfully"));

  }



 // ==================== CART CONTROLLER TESTS ====================



@Test

void cartController_CreateCart_Success() throws Exception {

  mockMvc = MockMvcBuilders.standaloneSetup(cartController).build();

   

  CartRequestDTO cartRequest = new CartRequestDTO();

  cartRequest.setUserId(1L);



  // Create UserResponseDTO for the user field

  UserResponseDTO userResponse = new UserResponseDTO();

  userResponse.setUserId(1L);

  userResponse.setUserName("testuser");

   

  CartResponseDTO cartResponse = new CartResponseDTO();

  cartResponse.setId(1L);

  cartResponse.setUser(userResponse); // Set the user object, not userId



  when(cartService.createCart(any(CartRequestDTO.class))).thenReturn(cartResponse);



  mockMvc.perform(post("/api/public/create-cart")

      .contentType(MediaType.APPLICATION_JSON)

      .content(objectMapper.writeValueAsString(cartRequest)))

      .andExpect(status().isCreated())

      .andExpect(jsonPath("$.id").value(1))

      .andExpect(jsonPath("$.user.userId").value(1)); // Check nested user object

}



@Test

void cartController_GetCartByUserId_Success() throws Exception {

  mockMvc = MockMvcBuilders.standaloneSetup(cartController).build();

   

  // Create UserResponseDTO for the user field

  UserResponseDTO userResponse = new UserResponseDTO();

  userResponse.setUserId(1L);

  userResponse.setUserName("testuser");

   

  CartResponseDTO cartResponse = new CartResponseDTO();

  cartResponse.setId(1L);

  cartResponse.setUser(userResponse); // Set the user object, not userId



  when(cartService.getCartByUserId(1L)).thenReturn(cartResponse);



  mockMvc.perform(get("/api/public/get-cart-by-user/{userId}", 1L))

      .andExpect(status().isOk())

      .andExpect(jsonPath("$.id").value(1))

      .andExpect(jsonPath("$.user.userId").value(1)); // Check nested user object

}



@Test

void cartController_GetAllCarts_Success() throws Exception {

  mockMvc = MockMvcBuilders.standaloneSetup(cartController).build();

   

  // Create UserResponseDTO for cart1

  UserResponseDTO user1 = new UserResponseDTO();

  user1.setUserId(1L);

  user1.setUserName("user1");

   

  // Create UserResponseDTO for cart2

  UserResponseDTO user2 = new UserResponseDTO();

  user2.setUserId(2L);

  user2.setUserName("user2");

   

  CartResponseDTO cart1 = new CartResponseDTO();

  cart1.setId(1L);

  cart1.setUser(user1);

   

  CartResponseDTO cart2 = new CartResponseDTO();

  cart2.setId(2L);

  cart2.setUser(user2);

   

  List<CartResponseDTO> carts = Arrays.asList(cart1, cart2);



  when(cartService.getAllCarts()).thenReturn(carts);



  mockMvc.perform(get("/api/public/get-all-carts"))

      .andExpect(status().isOk())

      .andExpect(jsonPath("$.length()").value(2))

      .andExpect(jsonPath("$[0].id").value(1))

      .andExpect(jsonPath("$[0].user.userId").value(1))

      .andExpect(jsonPath("$[1].id").value(2))

      .andExpect(jsonPath("$[1].user.userId").value(2));

}



  // ==================== USER CONTROLLER TESTS ====================



  @Test

  void userController_UpdateUser_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(userController).build();

     

    UserRequestDTO userRequest = new UserRequestDTO();

    userRequest.setUserName("updateduser");

    userRequest.setEmail("updated@example.com");



    UserResponseDTO userResponse = new UserResponseDTO();

    userResponse.setUserId(1L);

    userResponse.setUserName("updateduser");



    when(userService.updateUser(eq(1L), any(UserRequestDTO.class))).thenReturn(userResponse);



    mockMvc.perform(put("/api/public/update-user/{id}", 1L)

        .contentType(MediaType.APPLICATION_JSON)

        .content(objectMapper.writeValueAsString(userRequest)))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.userId").value(1))

        .andExpect(jsonPath("$.userName").value("updateduser"));

  }



  @Test

  void userController_GetUserById_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(userController).build();

     

    UserResponseDTO userResponse = new UserResponseDTO();

    userResponse.setUserId(1L);

    userResponse.setUserName("testuser");



    when(userService.getUserById(1L)).thenReturn(userResponse);



    mockMvc.perform(get("/api/public/get-user/{id}", 1L))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.userId").value(1))

        .andExpect(jsonPath("$.userName").value("testuser"));

  }



  @Test

  void userController_GetAllUsers_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(userController).build();

     

    UserResponseDTO user1 = new UserResponseDTO();

    user1.setUserId(1L);

    user1.setUserName("user1");

     

    UserResponseDTO user2 = new UserResponseDTO();

    user2.setUserId(2L);

    user2.setUserName("user2");

     

    List<UserResponseDTO> users = Arrays.asList(user1, user2);



    when(userService.getAllUsers()).thenReturn(users);



    mockMvc.perform(get("/api/admin/get-all-users"))

        .andExpect(status().isOk())

        .andExpect(jsonPath("$.length()").value(2))

        .andExpect(jsonPath("$[0].userId").value(1))

        .andExpect(jsonPath("$[1].userId").value(2));

  }



  @Test

  void userController_DeleteUser_Success() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(userController).build();

     

    doNothing().when(userService).deleteUser(1L);



    mockMvc.perform(delete("/api/public/delete-user/{id}", 1L))

        .andExpect(status().isNoContent());

  }



  // ==================== ERROR SCENARIO TESTS ====================



  @Test

  void paymentController_CreateCheckoutSession_Exception() throws Exception {

    mockMvc = MockMvcBuilders.standaloneSetup(paymentController).build();

     

    StripePaymentDTO stripePaymentDto = new StripePaymentDTO();



    when(stripePaymentService.createCheckoutSession(any(StripePaymentDTO.class), eq(1L)))

        .thenThrow(new RuntimeException("Service error"));



    mockMvc.perform(post("/api/payments/stripe/create-checkout-session/{orderId}", 1L)

        .contentType(MediaType.APPLICATION_JSON)

        .content(objectMapper.writeValueAsString(stripePaymentDto)))

        .andExpect(status().isInternalServerError())

        .andExpect(content().string("Error: Service error"));

  }

}


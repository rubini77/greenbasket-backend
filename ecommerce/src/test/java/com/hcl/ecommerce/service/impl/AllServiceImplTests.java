package com.hcl.ecommerce.service.impl;



import com.hcl.ecommerce.entity.*;

import com.hcl.ecommerce.exception.*;

import com.hcl.ecommerce.payload.*;

import com.hcl.ecommerce.repository.*;

import com.hcl.ecommerce.security.JwtUtils;

import com.hcl.ecommerce.security.service.UserDetailsImpl;

import com.hcl.ecommerce.service.CartService;
import com.hcl.ecommerce.service.FileService;
import com.hcl.ecommerce.util.*;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;

import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.modelmapper.ModelMapper;

import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.Authentication;

import org.springframework.security.core.GrantedAuthority;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.multipart.MultipartFile;



import jakarta.servlet.http.HttpServletRequest;

import jakarta.servlet.http.HttpServletResponse;

import java.io.ByteArrayInputStream;

import java.io.IOException;

import java.util.*;



import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.ArgumentMatchers.any;

import static org.mockito.Mockito.*;



@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class AllServiceImplTests {



  // Common Mocks

  @Mock private UserRepository usersRepository;

  @Mock private CartRepository cartRepository;

  @Mock private CartItemRepository cartItemRepository;

  @Mock private ProductRepository productRepository;

  @Mock private OrderRepository orderRepository;

  @Mock private OrderItemRepository orderItemRepository;

  @Mock private PaymentRepository paymentRepository;

   

  @Mock private UserConverter userConverter;

  @Mock private CartConverter cartConverter;

  @Mock private CartItemConverter cartItemConverter;

  @Mock private ProductConverter productConverter;

  @Mock private OrderConverter orderConverter;

  @Mock private OrderItemConverter orderItemConverter;

   

  @Mock private CartService cartService;

  @Mock private PasswordEncoder encoder;

  @Mock private JwtUtils jwtUtils;

  @Mock private AuthenticationManager authenticationManager;

  @Mock private FileService fileService;

  @Mock private ModelMapper modelMapper;

   

  @Mock private HttpServletResponse servletResponse;

  @Mock private HttpServletRequest servletRequest;

  @Mock private MultipartFile multipartFile;



  // Service Instances

  @InjectMocks private AuthServiceImpl authService;

  @InjectMocks private CartServiceImpl cartServiceInstance;

  @InjectMocks private CartItemServiceImpl cartItemService;

  @InjectMocks private ProductServiceImpl productService;

  @InjectMocks private OrderServiceImpl orderService;

  @InjectMocks private FileServiceImpl fileServiceInstance;



  // Test Data

  private User user;

  private Cart cart;

  private CartItem cartItem;

  private Product product;

  private Order order;

  private OrderItem orderItem;

  private Payment payment;

  private LoginRequestDTO loginRequest;

  private RegisterRequestDTO registerRequest;

  private CartRequestDTO cartRequest;

  private CartItemRequestDTO cartItemRequest;

  private ProductRequestDTO productRequest;

  private PaymentDTO paymentDTO;



  @BeforeEach

  void setUp() {

    // User setup

    user = new User();

    user.setUserId(1L);

    user.setUserName("testuser");

    user.setEmail("test@email.com");

    user.setPassword("encodedPassword");

    user.setAddress("Test Address");

    Set<AppRole> roles = new HashSet<>();

    roles.add(AppRole.ROLE_USER);

    user.setRoles(roles);



    // Cart setup

    cart = new Cart();

    cart.setId(1L);

    cart.setUser(user);

    cart.setTotalPrice(100.0);

    cart.setCartItems(new ArrayList<>());



    // Product setup

    product = new Product();

    product.setId(1L);

    product.setProductName("Test Product");

    product.setPrice(100.0);

    product.setDiscount(10.0);

    product.setSpecialPrice(90.0);

    product.setQuantity(50);



    // CartItem setup

    cartItem = new CartItem();

    cartItem.setCartItemId(1L);

    cartItem.setCart(cart);

    cartItem.setProduct(product);

    cartItem.setQuantity(2);

    cartItem.setProductPrice(90.0);

    cartItem.setDiscount(10.0);



    // Order setup

    order = new Order();

    order.setOrderId(1L);

    order.setEmail("test@email.com");

    order.setTotalAmount(180.0);

    order.setOrderStatus("PENDING");

    order.setOrderDate(java.time.LocalDate.now());



    // Payment setup

    payment = new Payment();

    payment.setPaymentId(1L);

    payment.setAmount(180.0);

    payment.setStatus("SUCCESS");



    // OrderItem setup

    orderItem = new OrderItem();

    orderItem.setOrderItemId(1L);

    orderItem.setOrder(order);

    orderItem.setProduct(product);

    orderItem.setQuantity(2);

    orderItem.setOrderedProductPrice(90.0);

    orderItem.setDiscount(10.0);



    // DTO setups

    loginRequest = new LoginRequestDTO();

    loginRequest.setUsername("testuser");

    loginRequest.setPassword("password");



    registerRequest = new RegisterRequestDTO();

    registerRequest.setUserName("testuser");

    registerRequest.setEmail("test@email.com");

    registerRequest.setPassword("password");

    registerRequest.setAddress("Test Address");



    cartRequest = new CartRequestDTO();

    cartRequest.setUserId(1L);



    cartItemRequest = new CartItemRequestDTO();

    cartItemRequest.setProductId(1L);

    cartItemRequest.setQuantity(2);



    productRequest = new ProductRequestDTO();

    productRequest.setProductName("Test Product");

    productRequest.setPrice(100.0);

    productRequest.setDiscount(10.0);

    productRequest.setSpecialPrice(90.0);

    productRequest.setQuantity(50);



    paymentDTO = new PaymentDTO();

    paymentDTO.setPaymentId(1L);

    paymentDTO.setAmount(180.0);

    paymentDTO.setStatus("SUCCESS");

  }



  // ============ AUTH SERVICE TESTS ============

  @Test

  void testAuthService_Register_Success() {

    // Setup

    when(usersRepository.existsByUserName("testuser")).thenReturn(false);

    when(usersRepository.existsByEmail("test@email.com")).thenReturn(false);

    when(userConverter.convertToEntity(registerRequest)).thenReturn(user);

    when(encoder.encode("password")).thenReturn("encodedPassword");

    when(usersRepository.save(any(User.class))).thenReturn(user);

     

    RegisterResponseDTO expectedResponse = new RegisterResponseDTO();

    when(userConverter.convertToRegisterResponseDto(user)).thenReturn(expectedResponse);



    // Execute

    RegisterResponseDTO result = authService.register(registerRequest);



    // Verify

    assertNotNull(result);

    verify(usersRepository, times(1)).save(any(User.class));

    verify(cartService, times(1)).createCart(any(CartRequestDTO.class));

  }



  @Test

  void testAuthService_Register_UserNameExists() {

    when(usersRepository.existsByUserName("testuser")).thenReturn(true);



    assertThrows(ResourceAlreadyExistsException.class, () -> {

      authService.register(registerRequest);

    });

  }



  @Test

  void testAuthService_Register_EmailExists() {

    when(usersRepository.existsByUserName("testuser")).thenReturn(false);

    when(usersRepository.existsByEmail("test@email.com")).thenReturn(true);



    assertThrows(ResourceAlreadyExistsException.class, () -> {

      authService.register(registerRequest);

    });

  }



  @Test

  void testAuthService_Logout() {

    String result = authService.logoutUser(servletResponse);

    assertEquals("Logout successful", result);

  }



  // ============ CART SERVICE TESTS ============

  @Test

  void testCartService_CreateCart_Success() {

    // Setup

    when(usersRepository.findById(1L)).thenReturn(Optional.of(user));

    when(cartRepository.save(any(Cart.class))).thenReturn(cart);

     

    CartResponseDTO expectedResponse = new CartResponseDTO();

    when(cartConverter.convertToResponseDto(cart)).thenReturn(expectedResponse);



    // Execute

    CartResponseDTO result = cartServiceInstance.createCart(cartRequest);



    // Verify

    assertNotNull(result);

    verify(cartRepository, times(1)).save(any(Cart.class));

  }



  @Test

  void testCartService_CreateCart_UserNotFound() {

    when(usersRepository.findById(1L)).thenReturn(Optional.empty());



    assertThrows(ResourceNotFoundException.class, () -> {

      cartServiceInstance.createCart(cartRequest);

    });

  }



  @Test

  void testCartService_GetCartByUserId_Success() {

    when(cartRepository.findByUserId(1L)).thenReturn(Optional.of(cart));

     

    CartResponseDTO expectedResponse = new CartResponseDTO();

    when(cartConverter.convertToResponseDto(cart)).thenReturn(expectedResponse);



    CartResponseDTO result = cartServiceInstance.getCartByUserId(1L);



    assertNotNull(result);

  }



  @Test

  void testCartService_GetCartByUserId_NotFound() {

    when(cartRepository.findByUserId(1L)).thenReturn(Optional.empty());



    assertThrows(ResourceNotFoundException.class, () -> {

      cartServiceInstance.getCartByUserId(1L);

    });

  }



  @Test

  void testCartService_GetCartById_Success() {

    when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));

     

    CartResponseDTO expectedResponse = new CartResponseDTO();

    when(cartConverter.convertToResponseDto(cart)).thenReturn(expectedResponse);



    CartResponseDTO result = cartServiceInstance.getCartById(1L);



    assertNotNull(result);

  }



  @Test

  void testCartService_GetAllCarts() {

    when(cartRepository.findAll()).thenReturn(List.of(cart));

    when(cartConverter.convertToResponseDto(cart)).thenReturn(new CartResponseDTO());



    List<CartResponseDTO> result = cartServiceInstance.getAllCarts();



    assertNotNull(result);

    assertFalse(result.isEmpty());

  }



  @Test

  void testCartService_DeleteCart() {

    when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));

    doNothing().when(cartRepository).deleteById(1L);



    cartServiceInstance.deleteCart(1L);



    verify(cartRepository, times(1)).deleteById(1L);

  }



  // ============ CART ITEM SERVICE TESTS ============

  @Test

  void testCartItemService_AddCartItem_Success() {

    // Setup

    when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));

    when(productRepository.findById(1L)).thenReturn(Optional.of(product));

    when(cartItemRepository.findCartItemByCartIdAndProductId(1L, 1L)).thenReturn(null);

    when(cartItemRepository.save(any(CartItem.class))).thenReturn(cartItem);

    when(cartRepository.save(any(Cart.class))).thenReturn(cart);

     

    CartItemResponseDTO expectedResponse = new CartItemResponseDTO();

    when(cartItemConverter.convertToResponseDto(cartItem)).thenReturn(expectedResponse);



    // Execute

    CartItemResponseDTO result = cartItemService.addCartItem(1L, cartItemRequest);



    // Verify

    assertNotNull(result);

    verify(cartItemRepository, times(1)).save(any(CartItem.class));

  }



  @Test

  void testCartItemService_AddCartItem_CartNotFound() {

    when(cartRepository.findById(1L)).thenReturn(Optional.empty());



    assertThrows(ResourceNotFoundException.class, () -> {

      cartItemService.addCartItem(1L, cartItemRequest);

    });

  }



  @Test

  void testCartItemService_GetItemsByCartId_Success() {

    cart.getCartItems().add(cartItem);

    when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));

    when(cartItemConverter.convertToResponseDto(cartItem)).thenReturn(new CartItemResponseDTO());



    List<CartItemResponseDTO> result = cartItemService.getItemsByCartId(1L);



    assertNotNull(result);

    assertFalse(result.isEmpty());

  }



  @Test

  void testCartItemService_UpdateProductQuantityInCart_Success() {

    // Setup

    when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));

    when(cartItemRepository.findCartItemByCartIdAndProductId(1L, 1L)).thenReturn(cartItem);

    when(productRepository.findById(1L)).thenReturn(Optional.of(product));

    when(cartItemRepository.save(any(CartItem.class))).thenReturn(cartItem);

    when(cartRepository.save(any(Cart.class))).thenReturn(cart);

     

    // FIXED: Create proper CartResponseDTO with initialized list

    CartResponseDTO cartResponse = new CartResponseDTO();

    cartResponse.setCartItems(new ArrayList<>());

    when(cartConverter.convertToResponseDto(cart)).thenReturn(cartResponse);

    when(cartItemConverter.convertToResponseDto(cartItem)).thenReturn(new CartItemResponseDTO());



    // Execute

    CartResponseDTO result = cartItemService.updateProductQuantityInCart(1L, 1L, 5);



    // Verify

    assertNotNull(result);

    verify(cartItemRepository, times(1)).save(any(CartItem.class));

  }



  @Test

  void testCartItemService_DeleteCartItem_Success() {

    when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));

    when(cartItemRepository.findCartItemByCartIdAndProductId(1L, 1L)).thenReturn(cartItem);

    doNothing().when(cartItemRepository).delete(cartItem);

    when(cartRepository.save(any(Cart.class))).thenReturn(cart);



    String result = cartItemService.deleteCartItem(1L, 1L);



    assertEquals("Product removed from cart", result);

    verify(cartItemRepository, times(1)).delete(cartItem);

  }



  @Test

  void testCartItemService_ClearCart_Success() {

    when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));

    when(cartItemRepository.findByCartId(1L)).thenReturn(List.of(cartItem));

    doNothing().when(cartItemRepository).deleteAll(anyList());

    when(cartRepository.save(any(Cart.class))).thenReturn(cart);



    String result = cartItemService.clearCart(1L);



    assertEquals("Cart cleared successfully", result);

    verify(cartItemRepository, times(1)).deleteAll(anyList());

  }



  // ============ PRODUCT SERVICE TESTS ============

  @Test

  void testProductService_AddProduct_Success() {

    when(productRepository.existsByProductName("Test Product")).thenReturn(false);

    when(productConverter.convertToEntity(productRequest)).thenReturn(product);

    when(productRepository.save(product)).thenReturn(product);

     

    ProductResponseDTO expectedResponse = new ProductResponseDTO();

    when(productConverter.convertToResponseDto(product)).thenReturn(expectedResponse);



    ProductResponseDTO result = productService.addProduct(productRequest);



    assertNotNull(result);

    verify(productRepository, times(1)).save(product);

  }



  @Test

  void testProductService_AddProduct_ProductExists() {

    when(productRepository.existsByProductName("Test Product")).thenReturn(true);



    assertThrows(ResourceAlreadyExistsException.class, () -> {

      productService.addProduct(productRequest);

    });

  }



  @Test

  void testProductService_GetAllProducts() {

    when(productRepository.findAll()).thenReturn(List.of(product));

    when(productConverter.convertToResponseDto(product)).thenReturn(new ProductResponseDTO());



    List<ProductResponseDTO> result = productService.getAllProducts();



    assertNotNull(result);

    assertFalse(result.isEmpty());

  }



  @Test

  void testProductService_GetProductById_Success() {

    when(productRepository.findById(1L)).thenReturn(Optional.of(product));

    when(productConverter.convertToResponseDto(product)).thenReturn(new ProductResponseDTO());



    ProductResponseDTO result = productService.getProductById(1L);



    assertNotNull(result);

  }



  @Test

  void testProductService_GetProductById_NotFound() {

    when(productRepository.findById(1L)).thenReturn(Optional.empty());



    assertThrows(ResourceNotFoundException.class, () -> {

      productService.getProductById(1L);

    });

  }



  @Test

  void testProductService_UpdateProduct_Success() {

    when(productRepository.findById(1L)).thenReturn(Optional.of(product));

    when(productRepository.save(product)).thenReturn(product);

    when(productConverter.convertToResponseDto(product)).thenReturn(new ProductResponseDTO());



    ProductResponseDTO result = productService.updateProduct(1L, productRequest);



    assertNotNull(result);

    verify(productRepository, times(1)).save(product);

  }



  @Test

  void testProductService_DeleteProduct() {

    when(productRepository.findById(1L)).thenReturn(Optional.of(product));

    doNothing().when(productRepository).deleteById(1L);



    productService.deleteProduct(1L);



    verify(productRepository, times(1)).deleteById(1L);

  }



  @Test

  void testProductService_SearchProductByKeyword() {

    when(productRepository.findByProductNameContainingIgnoreCase("test")).thenReturn(List.of(product));

    when(modelMapper.map(product, ProductResponseDTO.class)).thenReturn(new ProductResponseDTO());



    List<ProductResponseDTO> result = productService.searchProductByKeyword("test");



    assertNotNull(result);

    assertFalse(result.isEmpty());

  }



  // ============ ORDER SERVICE TESTS (FIXED) ============

  @Test

  void testOrderService_PlaceOrder_Success() {

    // Setup

    cart.getCartItems().add(cartItem);

    when(usersRepository.findById(1L)).thenReturn(Optional.of(user));

    when(cartRepository.findByUserId(1L)).thenReturn(Optional.of(cart));

    when(orderRepository.save(any(Order.class))).thenReturn(order);

    when(paymentRepository.save(any(Payment.class))).thenReturn(payment);

    when(orderItemRepository.saveAll(anyList())).thenReturn(List.of(orderItem));

    when(cartRepository.save(any(Cart.class))).thenReturn(cart);

    when(productRepository.save(any(Product.class))).thenReturn(product);

     

    // FIXED: Create OrderResponseDTO with initialized orderItems list

    OrderResponseDTO orderResponse = new OrderResponseDTO();

    orderResponse.setOrderItems(new ArrayList<>());

    when(orderConverter.convertToResponseDto(order)).thenReturn(orderResponse);

    when(orderItemConverter.convertToResponseDto(orderItem)).thenReturn(new OrderItemResponseDTO());



    // Execute

    OrderResponseDTO result = orderService.placeOrder(1L, "Test Address", paymentDTO);



    // Verify

    assertNotNull(result);

    verify(orderRepository, times(2)).save(any(Order.class));

    verify(orderItemRepository, times(1)).saveAll(anyList());

  }



  @Test

  void testOrderService_PlaceOrder_EmptyCart() {

    when(usersRepository.findById(1L)).thenReturn(Optional.of(user));

    when(cartRepository.findByUserId(1L)).thenReturn(Optional.of(cart));



    assertThrows(APIException.class, () -> {

      orderService.placeOrder(1L, "Test Address", paymentDTO);

    });

  }



  @Test

  void testOrderService_GetOrderById_Success() {

    when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

    when(orderItemRepository.findByOrder(order)).thenReturn(List.of(orderItem));

     

    // FIXED: Initialize orderItems list

    OrderResponseDTO orderResponse = new OrderResponseDTO();

    orderResponse.setOrderItems(new ArrayList<>());

    when(orderConverter.convertToResponseDto(order)).thenReturn(orderResponse);

    when(orderItemConverter.convertToResponseDto(orderItem)).thenReturn(new OrderItemResponseDTO());



    OrderResponseDTO result = orderService.getOrderById(1L);



    assertNotNull(result);

  }



  @Test

  void testOrderService_GetOrdersByUserId() {

    when(usersRepository.findById(1L)).thenReturn(Optional.of(user));

    when(orderRepository.findByEmailOrderByOrderDateDesc("test@email.com")).thenReturn(List.of(order));

    when(orderItemRepository.findByOrder(order)).thenReturn(List.of(orderItem));

     

    // FIXED: Initialize orderItems list

    OrderResponseDTO orderResponse = new OrderResponseDTO();

    orderResponse.setOrderItems(new ArrayList<>());

    when(orderConverter.convertToResponseDto(order)).thenReturn(orderResponse);

    when(orderItemConverter.convertToResponseDto(orderItem)).thenReturn(new OrderItemResponseDTO());



    List<OrderResponseDTO> result = orderService.getOrdersByUserId(1L);



    assertNotNull(result);

    assertFalse(result.isEmpty());

  }



  @Test

  void testOrderService_GetAllOrders() {

    when(orderRepository.findAllByOrderByOrderDateDesc()).thenReturn(List.of(order));

    when(orderItemRepository.findByOrder(order)).thenReturn(List.of(orderItem));

     

    // FIXED: Initialize orderItems list

    OrderResponseDTO orderResponse = new OrderResponseDTO();

    orderResponse.setOrderItems(new ArrayList<>());

    when(orderConverter.convertToResponseDto(order)).thenReturn(orderResponse);

    when(orderItemConverter.convertToResponseDto(orderItem)).thenReturn(new OrderItemResponseDTO());



    List<OrderResponseDTO> result = orderService.getAllOrders();



    assertNotNull(result);

    assertFalse(result.isEmpty());

  }



  @Test

  void testOrderService_UpdateOrderStatus_Success() {

    when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

    when(orderRepository.save(order)).thenReturn(order);

    when(orderItemRepository.findByOrder(order)).thenReturn(List.of(orderItem));

     

    // FIXED: Initialize orderItems list

    OrderResponseDTO orderResponse = new OrderResponseDTO();

    orderResponse.setOrderItems(new ArrayList<>());

    when(orderConverter.convertToResponseDto(order)).thenReturn(orderResponse);

    when(orderItemConverter.convertToResponseDto(orderItem)).thenReturn(new OrderItemResponseDTO());



    OrderResponseDTO result = orderService.updateOrderStatus(1L, "CONFIRMED");



    assertNotNull(result);

    verify(orderRepository, times(1)).save(order);

  }



  @Test

  void testOrderService_CancelOrder_Success() {

    order.setOrderStatus("PENDING");

    when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

    when(orderRepository.save(order)).thenReturn(order);

    when(orderItemRepository.findByOrder(order)).thenReturn(List.of(orderItem));

     

    // FIXED: Initialize orderItems list

    OrderResponseDTO orderResponse = new OrderResponseDTO();

    orderResponse.setOrderItems(new ArrayList<>());

    when(orderConverter.convertToResponseDto(order)).thenReturn(orderResponse);

    when(orderItemConverter.convertToResponseDto(orderItem)).thenReturn(new OrderItemResponseDTO());



    OrderResponseDTO result = orderService.cancelOrder(1L);



    assertNotNull(result);

    assertEquals("CANCELLED", order.getOrderStatus());

  }



  // ============ FILE SERVICE TESTS (FIXED) ============

  @Test

  void testFileService_UploadImage() throws IOException {

    // Setup

    String testPath = System.getProperty("java.io.tmpdir");

    when(multipartFile.getOriginalFilename()).thenReturn("test.jpg");

    when(multipartFile.getInputStream()).thenReturn(new ByteArrayInputStream("test".getBytes()));



    // Execute

    String result = fileServiceInstance.uploadImage(testPath, multipartFile);



    // Verify

    assertNotNull(result);

    assertTrue(result.endsWith(".jpg"));

  }





}
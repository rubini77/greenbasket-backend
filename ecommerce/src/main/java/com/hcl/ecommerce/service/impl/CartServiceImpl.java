package com.hcl.ecommerce.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hcl.ecommerce.entity.Cart;
import com.hcl.ecommerce.entity.User;
import com.hcl.ecommerce.exception.ResourceNotFoundException;
import com.hcl.ecommerce.payload.CartRequestDTO;
import com.hcl.ecommerce.payload.CartResponseDTO;
import com.hcl.ecommerce.repository.CartRepository;
import com.hcl.ecommerce.repository.UserRepository;
import com.hcl.ecommerce.service.CartService;
import com.hcl.ecommerce.util.CartConverter;

/**
 * Service implementation for cart operations including creation, retrieval,
 * and deletion of shopping carts.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartConverter cartConverter;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * Creates a new shopping cart for the specified user.
     * 
     * @param cartRequest the cart request containing user ID
     * @return the created cart response DTO
     * @throws ResourceNotFoundException if user is not found
     */
    @Override
    public CartResponseDTO createCart(CartRequestDTO cartRequest) {
        User user = userRepository.findById(cartRequest.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", cartRequest.getUserId()));

        Cart cart = new Cart();
        cart.setUser(user);
        cart.setTotalPrice(0.0);

        Cart savedCart = cartRepository.save(cart);
        return cartConverter.convertToResponseDto(savedCart);
    }

    /**
     * Retrieves a cart by user ID.
     * 
     * @param userId the ID of the user
     * @return the cart response DTO
     * @throws ResourceNotFoundException if cart is not found for the user
     */
    @Override
    public CartResponseDTO getCartByUserId(Long userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart", "userId", userId));
        return cartConverter.convertToResponseDto(cart);
    }

    /**
     * Retrieves a cart by cart ID.
     * 
     * @param cartId the ID of the cart
     * @return the cart response DTO
     * @throws ResourceNotFoundException if cart is not found
     */
    @Override
    public CartResponseDTO getCartById(Long cartId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart", "cartId", cartId));
        return cartConverter.convertToResponseDto(cart);
    }

    /**
     * Retrieves all carts in the system.
     * 
     * @return list of all cart response DTOs
     */
    @Override
    public List<CartResponseDTO> getAllCarts() {
        List<CartResponseDTO> carts = cartRepository.findAll().stream().map(cartConverter::convertToResponseDto)
                .toList();
        return carts;
    }

    /**
     * Deletes a cart by its ID.
     * 
     * @param cartId the ID of the cart to delete
     * @throws ResourceNotFoundException if cart is not found
     */
    @Override
    public void deleteCart(Long cartId) {
        cartRepository.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("Cart", "cartId", cartId));
        cartRepository.deleteById(cartId);
    }
}
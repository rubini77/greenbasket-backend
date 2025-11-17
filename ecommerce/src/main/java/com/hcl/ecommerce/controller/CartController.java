package com.hcl.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.ecommerce.payload.CartRequestDTO;
import com.hcl.ecommerce.payload.CartResponseDTO;
import com.hcl.ecommerce.service.CartService;

import jakarta.validation.Valid;


/**
 * REST controller for cart-related endpoints.
 * <p>
 * Handles creation, retrieval, and deletion of carts for users and admins.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {

    

    @Autowired
    private CartService cartService;

    /**
     * Creates a new cart for the authenticated user.
     *
     * @param dto the cart request payload
     * @return the created cart response DTO
     */
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/public/create-cart")
    public ResponseEntity<CartResponseDTO> createCart(@RequestBody @Valid CartRequestDTO dto) {
        return new ResponseEntity<CartResponseDTO>(cartService.createCart(dto), HttpStatus.CREATED);
    }

    /**
     * Retrieves the cart for a specific user by user ID.
     *
     * @param userId the user ID
     * @return the cart response DTO
     */
//    @PreAuthorize("hasRole('USER')")
    @GetMapping("/public/get-cart-by-user/{userId}")
    public ResponseEntity<CartResponseDTO> getCartByUserId(@PathVariable Long userId) {
        CartResponseDTO cart = cartService.getCartByUserId(userId);
        return new ResponseEntity<CartResponseDTO>(cart, HttpStatus.OK);
    }

    /**
     * Retrieves a cart by its ID.
     *
     * @param id the cart ID
     * @return the cart response DTO
     */
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/public/get-cart/{id}")
    public ResponseEntity<CartResponseDTO> getCart(@PathVariable Long id) {
        return new ResponseEntity<CartResponseDTO>(cartService.getCartById(id), HttpStatus.OK);
    }

    /**
     * Retrieves all carts. Accessible only by admin users.
     *
     * @return a list of cart response DTOs
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/public/get-all-carts")
    public ResponseEntity<List<CartResponseDTO>> getAllCarts() {
        return new ResponseEntity<List<CartResponseDTO>>(cartService.getAllCarts(), HttpStatus.OK);
    }

    /**
     * Deletes a cart by its ID for the authenticated user.
     *
     * @param id the cart ID
     * @return no content response
     */
    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("/public/delete-cart/{id}")
    public ResponseEntity<Void> deleteCart(@PathVariable Long id) {
        cartService.deleteCart(id);
        return ResponseEntity.noContent().build();
    }
}


/**
 * REST controller for cart item-related endpoints.
 * <p>
 * Handles adding, retrieving, updating, and deleting cart items for users and admins.
 */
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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.ecommerce.payload.CartItemRequestDTO;
import com.hcl.ecommerce.payload.CartItemResponseDTO;
import com.hcl.ecommerce.payload.CartResponseDTO;
import com.hcl.ecommerce.service.CartItemService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class CartItemController {

    @Autowired
    private CartItemService cartItemService;

    /**
     * Adds an item to the specified cart.
     *
     * @param cartId the cart ID
     * @param dto the cart item request payload
     * @return the created cart item response DTO
     */
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/public/add-cart-item/{cartId}")
    public ResponseEntity<CartItemResponseDTO> addItem(@PathVariable Long cartId, @RequestBody CartItemRequestDTO dto) {
        return new ResponseEntity<CartItemResponseDTO>(cartItemService.addCartItem(cartId, dto), HttpStatus.CREATED);
    }

    /**
     * Retrieves all items for a specific cart.
     *
     * @param cartId the cart ID
     * @return a list of cart item response DTOs
     */
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/public/get-cart-items/{cartId}")
    public ResponseEntity<List<CartItemResponseDTO>> getItemsByCart(@PathVariable Long cartId) {
        return new ResponseEntity<List<CartItemResponseDTO>>(cartItemService.getItemsByCartId(cartId), HttpStatus.OK);
    }

    /**
     * Updates the quantity of a product in the cart.
     *
     * @param cartId the cart ID
     * @param productId the product ID
     * @param quantity the new quantity
     * @return the updated cart response DTO
     */
    @PreAuthorize("hasRole('USER')")
    @PutMapping("/public/update-product-qty/{cartId}/product/{productId}/quantity")
    public ResponseEntity<CartResponseDTO> updateProductQuantity(@PathVariable Long cartId, @PathVariable Long productId,
                                                                @RequestParam Integer quantity) {
        CartResponseDTO updatedCart = cartItemService.updateProductQuantityInCart(cartId, productId, quantity);
        return ResponseEntity.ok(updatedCart);
    }

    /**
     * Updates product details (price/discount) in the cart.
     *
     * @param cartId the cart ID
     * @param productId the product ID
     * @return a message indicating update status
     */
    @PreAuthorize("hasRole('USER')")
    @PutMapping("/public/update-product/{cartId}/product/{productId}/update")
    public ResponseEntity<String> updateProductInCart(@PathVariable Long cartId, @PathVariable Long productId) {
        cartItemService.updateProductInCart(cartId, productId);
        return ResponseEntity.ok("Product details updated in cart");
    }

    /**
     * Deletes a product from the cart.
     *
     * @param cartId the cart ID
     * @param productId the product ID
     * @return a message indicating deletion status
     */
    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("/public/delete-product/{cartId}/product/{productId}")
    public ResponseEntity<String> deleteProductFromCart(@PathVariable Long cartId, @PathVariable Long productId) {
        String message = cartItemService.deleteCartItem(cartId, productId);
        return ResponseEntity.ok(message);
    }

    /**
     * Clears all items from the specified cart.
     *
     * @param cartId the cart ID
     * @return a message indicating clear status
     */
    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("/public/clear-cart/{cartId}")
    public ResponseEntity<String> clearCart(@PathVariable Long cartId) {
        String message = cartItemService.clearCart(cartId);
        return ResponseEntity.ok(message);
    }
}

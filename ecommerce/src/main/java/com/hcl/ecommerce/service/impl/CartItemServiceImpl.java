package com.hcl.ecommerce.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hcl.ecommerce.client.StockClient;
import com.hcl.ecommerce.entity.Cart;
import com.hcl.ecommerce.entity.CartItem;
import com.hcl.ecommerce.entity.Product;
import com.hcl.ecommerce.exception.APIException;
import com.hcl.ecommerce.exception.OutOfStockException;
import com.hcl.ecommerce.exception.ResourceNotFoundException;
import com.hcl.ecommerce.payload.CartItemRequestDTO;
import com.hcl.ecommerce.payload.CartItemResponseDTO;
import com.hcl.ecommerce.payload.CartResponseDTO;
import com.hcl.ecommerce.repository.CartItemRepository;
import com.hcl.ecommerce.repository.CartRepository;
import com.hcl.ecommerce.repository.ProductRepository;
import com.hcl.ecommerce.service.CartItemService;
import com.hcl.ecommerce.util.CartConverter;
import com.hcl.ecommerce.util.CartItemConverter;

/**
 * Service implementation for cart item operations including adding, updating,
 * retrieving, and removing items from shopping carts.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Service
public class CartItemServiceImpl implements CartItemService {
	@Autowired
	private CartItemRepository cartItemRepository;
	@Autowired
	private CartRepository cartRepository;
	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private CartConverter cartConverter;

	@Autowired
	private CartItemConverter cartItemConverter;

	@Autowired
	private StockClient stockClient;

	/**
	 * Adds a new item to the specified cart.
	 * 
	 * @param cartId the ID of the cart to add the item to
	 * @param dto    the cart item request containing product and quantity details
	 * @return the created cart item response DTO
	 * @throws ResourceNotFoundException if cart or product is not found
	 */
	@Override
	public CartItemResponseDTO addCartItem(Long cartId, CartItemRequestDTO dto) {

		Cart cart = cartRepository.findById(cartId)
				.orElseThrow(() -> new ResourceNotFoundException("Cart", "id", cartId));

		Product product = productRepository.findById(dto.getProductId())
				.orElseThrow(() -> new ResourceNotFoundException("Product", "id", dto.getProductId()));

		CartItem item = new CartItem();
		item.setCart(cart);
		item.setProduct(product);

		// FIXED: Better stock checking and refill logic
		if (dto.getQuantity() > product.getQuantity()) {
			int randomStockValue = stockClient.generateRandomStockValue(dto.getQuantity());
			product.setQuantity(randomStockValue);
			productRepository.save(product);
		}

		item.setQuantity(dto.getQuantity());
		item.setDiscount(product.getDiscount());
		item.setProductPrice(product.getSpecialPrice());

		cart.getCartItems().add(item);
		cart.setTotalPrice(cart.getTotalPrice() + (item.getProductPrice() * item.getQuantity()));

		CartItem savedItem = cartItemRepository.save(item);
		cartRepository.save(cart);

		return cartItemConverter.convertToResponseDto(savedItem);
	}

	/**
	 * Retrieves all items from the specified cart.
	 * 
	 * @param cartId the ID of the cart to retrieve items from
	 * @return list of cart item response DTOs
	 * @throws ResourceNotFoundException if cart is not found
	 */
	@Override
	public List<CartItemResponseDTO> getItemsByCartId(Long cartId) {
		Cart cart = cartRepository.findById(cartId)
				.orElseThrow(() -> new ResourceNotFoundException("Cart", "cartId", cartId));
		return cart.getCartItems().stream().map(cartItemConverter::convertToResponseDto).toList();
	}

	/**
	 * Updates the quantity of a product in the cart.
	 * 
	 * @param cartId      the ID of the cart
	 * @param productId   the ID of the product to update
	 * @param newQuantity the new quantity to set
	 * @return the updated cart response DTO
	 * @throws APIException              if quantity is invalid
	 * @throws ResourceNotFoundException if cart, cart item, or product is not found
	 */
	@Override
	public CartResponseDTO updateProductQuantityInCart(Long cartId, Long productId, Integer newQuantity) {
		if (newQuantity == null || newQuantity < 0) {
			throw new APIException("Quantity must be >= 0");
		}
		Cart cart = cartRepository.findById(cartId)
				.orElseThrow(() -> new ResourceNotFoundException("Cart", "cartId", cartId));

		CartItem cartItem = cartItemRepository.findCartItemByCartIdAndProductId(cartId, productId);

		if (cartItem == null) {
			throw new ResourceNotFoundException("CartItem", "productId", productId);
		}
		Product product = productRepository.findById(productId)
				.orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));

		int oldQty = cartItem.getQuantity();
		double unitPrice = cartItem.getProductPrice();
		int diff = newQuantity - oldQty;

		if (newQuantity == 0) {
			cart.setTotalPrice(cart.getTotalPrice() - (oldQty * unitPrice));
			cartItemRepository.delete(cartItem);
			cart.getCartItems().removeIf(ci -> ci.getCartItemId().equals(cartItem.getCartItemId()));
		} else {
			if (diff > 0 && product.getQuantity() <= diff) {
				int randomStockValue = stockClient.generateRandomStockValue(newQuantity);
				product.setQuantity(randomStockValue);
				productRepository.save(product);
			}
			cartItem.setQuantity(newQuantity);
			cartItemRepository.save(cartItem);
			cart.setTotalPrice(cart.getTotalPrice() + (diff * unitPrice));
		}

		productRepository.save(product);
		cartRepository.save(cart);
		CartResponseDTO cartResponseDTO = cartConverter.convertToResponseDto(cart);
		List<CartItemResponseDTO> productsDTO = cart.getCartItems().stream()
				.map(cartItemConverter::convertToResponseDto).toList();
		cartResponseDTO.setCartItems(productsDTO);
		return cartResponseDTO;
	}

	/**
	 * Updates product details in the cart when product information changes.
	 * 
	 * @param cartId    the ID of the cart
	 * @param productId the ID of the product to update
	 * @throws ResourceNotFoundException if cart, cart item, or product is not found
	 */
	@Override
	public void updateProductInCart(Long cartId, Long productId) {
		cartRepository.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("Cart", "cartId", cartId));
		CartItem cartItem = cartItemRepository.findCartItemByCartIdAndProductId(cartId, productId);
		if (cartItem == null) {
			throw new ResourceNotFoundException("CartItem", "productId", productId);
		}
		Product product = productRepository.findById(productId)
				.orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));
		cartItem.setProductPrice(product.getSpecialPrice());
		cartItem.setDiscount(product.getDiscount());
		cartItemRepository.save(cartItem);
	}

	/**
	 * Removes a specific product from the cart.
	 * 
	 * @param cartId    the ID of the cart
	 * @param productId the ID of the product to remove
	 * @return success message
	 * @throws ResourceNotFoundException if cart or cart item is not found
	 */
	@Override
	public String deleteCartItem(Long cartId, Long productId) {
		Cart cart = cartRepository.findById(cartId)
				.orElseThrow(() -> new ResourceNotFoundException("Cart", "cartId", cartId));
		CartItem cartItem = cartItemRepository.findCartItemByCartIdAndProductId(cartId, productId);
		if (cartItem == null) {
			throw new ResourceNotFoundException("CartItem", "productId", productId);
		}
		double itemTotal = cartItem.getQuantity() * cartItem.getProductPrice();
		cart.setTotalPrice(cart.getTotalPrice() - itemTotal);
		cartItemRepository.delete(cartItem);
		cartRepository.save(cart);

		return "Product removed from cart";
	}

	/**
	 * Removes all items from the cart and resets the total price.
	 * 
	 * @param cartId the ID of the cart to clear
	 * @return success message
	 * @throws ResourceNotFoundException if cart is not found
	 */
	@Override
	public String clearCart(Long cartId) {
		Cart cart = cartRepository.findById(cartId)
				.orElseThrow(() -> new ResourceNotFoundException("Cart", "cartId", cartId));
		List<CartItem> cartItems = cartItemRepository.findByCartId(cartId);
		cartItemRepository.deleteAll(cartItems);
		cart.setTotalPrice(0.0);
		cartRepository.save(cart);

		return "Cart cleared successfully";
	}
}
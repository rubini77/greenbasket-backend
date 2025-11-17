
package com.hcl.ecommerce.controller;

import java.io.IOException;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.hcl.ecommerce.payload.ProductRequestDTO;
import com.hcl.ecommerce.payload.ProductResponseDTO;
import com.hcl.ecommerce.service.ProductService;

/**
 * REST controller for product-related endpoints.
 * <p>
 * Handles adding, retrieving, updating, deleting products, updating product images, and searching products.
 */
@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;

    /**
     * Returns a simple hello message.
     *
     * @return "Hello World" string
     */
    @GetMapping("/public/hello")
    public String helloMethod() {
        return "Hello World";
    }

    /**
     * Adds a new product (admin only).
     *
     * @param productRequest the product request payload
     * @return the created product response DTO
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/add-product")
    public ResponseEntity<ProductResponseDTO> addProduct(@RequestBody ProductRequestDTO productRequest) {
        ProductResponseDTO savedProduct = productService.addProduct(productRequest);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }

    /**
     * Retrieves a product by its ID.
     *
     * @param id the product ID
     * @return the product response DTO
     */
    @GetMapping("/public/get-product/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id) {
        ProductResponseDTO product = productService.getProductById(id);
        return new ResponseEntity<>(product, HttpStatus.OK);
    }

    /**
     * Updates a product by its ID (admin only).
     *
     * @param id the product ID
     * @param productRequest the product request payload
     * @return the updated product response DTO
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/admin/update-product/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable Long id,
                                                           @RequestBody ProductRequestDTO productRequest) {
        ProductResponseDTO updatedProduct = productService.updateProduct(id, productRequest);
        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }

    /**
     * Retrieves all products.
     *
     * @return a list of product response DTOs
     */
    @GetMapping("/public/get-all-products")
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        List<ProductResponseDTO> products = productService.getAllProducts();
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    /**
     * Deletes a product by its ID (admin only).
     *
     * @param id the product ID
     * @return no content response
     */
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/admin/delete-product/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Updates the image of a product by its ID (admin only).
     *
     * @param id the product ID
     * @param productImage the product image file
     * @return the updated product response DTO
     * @throws IOException if image processing fails
     */
    @PutMapping(value = "/admin/update-product-image/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ProductResponseDTO> updateProductImage(@PathVariable Long id,
                                                                @RequestParam MultipartFile productImage) throws IOException {
        ProductResponseDTO updatedProduct = productService.updateProductImage(id, productImage);
        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }

    /**
     * Retrieves a product image by its file name.
     *
     * @param fileName the image file name
     * @return the image resource
     * @throws IOException if image retrieval fails
     */
    @GetMapping("/public/get-product-image/{fileName}")
    public ResponseEntity<Resource> getImage(@PathVariable String fileName) throws IOException {
        Path imagePath = Paths.get("images", fileName);
        if (!Files.exists(imagePath)) {
            return ResponseEntity.notFound().build();
        }
        Resource resource = new UrlResource(imagePath.toUri());
        String contentType = Files.probeContentType(imagePath);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType)).body(resource);
    }

    /**
     * Searches products by keyword (admin only).
     *
     * @param keyword the search keyword
     * @return a list of matching product response DTOs
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/public/products/search")
    public ResponseEntity<List<ProductResponseDTO>> searchProducts(@RequestParam("keyword") String keyword) {
        List<ProductResponseDTO> result = productService.searchProductByKeyword(keyword);
        return ResponseEntity.ok(result);
    }
}

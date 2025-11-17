package com.hcl.ecommerce.service;

import java.io.IOException;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import com.hcl.ecommerce.payload.ProductRequestDTO;
import com.hcl.ecommerce.payload.ProductResponseDTO;

/**
 * Service interface for product operations including creation, retrieval,
 * updating, deletion, and image management.
 * 
 * @author Rubini S
 * @version 1.0
 */
public interface ProductService {
    
    ProductResponseDTO addProduct(ProductRequestDTO productRequest);
    
    List<ProductResponseDTO> getAllProducts();

    ProductResponseDTO updateProduct(Long productId, ProductRequestDTO productRequest);

    void deleteProduct(Long productId);

    List<ProductResponseDTO> searchProductByKeyword(String keyword);

    ProductResponseDTO getProductById(Long productId);
    
    ProductResponseDTO updateProductImage(Long productId, MultipartFile image) throws IOException;
}
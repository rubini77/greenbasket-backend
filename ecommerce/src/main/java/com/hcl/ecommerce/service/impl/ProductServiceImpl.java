package com.hcl.ecommerce.service.impl;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.hcl.ecommerce.payload.ProductRequestDTO;
import com.hcl.ecommerce.payload.ProductResponseDTO;
import com.hcl.ecommerce.entity.Product;
import com.hcl.ecommerce.exception.APIException;
import com.hcl.ecommerce.exception.ResourceAlreadyExistsException;
import com.hcl.ecommerce.exception.ResourceNotFoundException;
import com.hcl.ecommerce.repository.ProductRepository;
import com.hcl.ecommerce.service.FileService;
import com.hcl.ecommerce.service.ProductService;
import com.hcl.ecommerce.util.ProductConverter;

/**
 * Service implementation for product operations including creation, retrieval,
 * updating, deletion, and image management of products.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductConverter productConverter;

    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private FileService fileService;

    @Value("${project.image}")
    private String path;

    @Autowired
    private ModelMapper modelMapper;
    
    /**
     * Creates a new product in the system.
     * 
     * @param productRequest the product request containing product details
     * @return the created product response DTO
     * @throws ResourceAlreadyExistsException if product name already exists
     */
    @Override
    public ProductResponseDTO addProduct(ProductRequestDTO productRequest) {
        if (productRepository.existsByProductName(productRequest.getProductName())) {
            throw new ResourceAlreadyExistsException("Product", "name", productRequest.getProductName());
        }

        Product product = productConverter.convertToEntity(productRequest);
        productRepository.save(product);
        return productConverter.convertToResponseDto(product);
    }

    /**
     * Retrieves all products from the system.
     * 
     * @return list of all product response DTOs
     */
    @Override
    public List<ProductResponseDTO> getAllProducts() {
        List<ProductResponseDTO> products = productRepository.findAll().stream()
                .map(productConverter::convertToResponseDto).toList();
        return products;
    }

    /**
     * Updates an existing product with new details.
     * 
     * @param productId the ID of the product to update
     * @param productRequest the product request containing updated details
     * @return the updated product response DTO
     * @throws ResourceNotFoundException if product is not found
     */
    @Override
    public ProductResponseDTO updateProduct(Long productId, ProductRequestDTO productRequest) {
        Product productToBeUpdated = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));
        productToBeUpdated.setCategory(productRequest.getCategory());
        productToBeUpdated.setProductName(productRequest.getProductName());
        productToBeUpdated.setBrandName(productRequest.getBrandName());
        productToBeUpdated.setQuantity(productRequest.getQuantity());
        productToBeUpdated.setPrice(productRequest.getPrice());
        productToBeUpdated.setDiscount(productRequest.getDiscount());
        productToBeUpdated.setSpecialPrice(productRequest.getSpecialPrice());
        productRepository.save(productToBeUpdated);
        return productConverter.convertToResponseDto(productToBeUpdated);
    }

    /**
     * Deletes a product from the system.
     * 
     * @param productId the ID of the product to delete
     * @throws ResourceNotFoundException if product is not found
     */
    @Override
    public void deleteProduct(Long productId) {
        productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));
        productRepository.deleteById(productId);
    }

    /**
     * Retrieves a specific product by its ID.
     * 
     * @param productId the ID of the product to retrieve
     * @return the product response DTO
     * @throws ResourceNotFoundException if product is not found
     */
    @Override
    public ProductResponseDTO getProductById(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));
        return productConverter.convertToResponseDto(product);
    }

    /**
     * Updates the image of a specific product.
     * 
     * @param productId the ID of the product to update
     * @param image the multipart file containing the new image
     * @return the updated product response DTO
     * @throws IOException if file upload fails
     * @throws ResourceNotFoundException if product is not found
     * @throws APIException if product cannot be found in database
     */
    @Override
    public ProductResponseDTO updateProductImage(Long productId, MultipartFile image) throws IOException {
        Product productFromDB = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));

        if (productFromDB == null) {
            throw new APIException("Product not found with productId: " + productId);
        }

        String fileName = fileService.uploadImage(path, image);
        productFromDB.setImage(fileName);
        Product updatedProduct = productRepository.save(productFromDB);

        return modelMapper.map(updatedProduct, ProductResponseDTO.class);
    }

    /**
     * Searches for products by keyword in product names (case-insensitive).
     * 
     * @param keyword the search keyword
     * @return list of product response DTOs matching the search criteria
     */
    @Override
    public List<ProductResponseDTO> searchProductByKeyword(String keyword) {
        List<Product> products = productRepository.findByProductNameContainingIgnoreCase(keyword);
        return products.stream()
                .map(product -> modelMapper.map(product, ProductResponseDTO.class))
                .collect(Collectors.toList());
    }
}
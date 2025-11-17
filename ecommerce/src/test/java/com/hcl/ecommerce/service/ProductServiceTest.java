package com.hcl.ecommerce.service;

import com.hcl.ecommerce.entity.Product;
import com.hcl.ecommerce.exception.ResourceAlreadyExistsException;
import com.hcl.ecommerce.exception.ResourceNotFoundException;
import com.hcl.ecommerce.payload.ProductRequestDTO;
import com.hcl.ecommerce.payload.ProductResponseDTO;
import com.hcl.ecommerce.repository.ProductRepository;
import com.hcl.ecommerce.service.impl.ProductServiceImpl;
import com.hcl.ecommerce.util.ProductConverter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductConverter productConverter;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void testAddProduct_Success() {
        ProductRequestDTO requestDTO = new ProductRequestDTO();
        requestDTO.setProductName("Test Product");

        Product product = new Product();
        product.setId(1L);

        ProductResponseDTO responseDTO = new ProductResponseDTO();
        responseDTO.setId(1L);

        when(productRepository.existsByProductName("Test Product")).thenReturn(false);
        when(productConverter.convertToEntity(requestDTO)).thenReturn(product);
        when(productRepository.save(product)).thenReturn(product);
        when(productConverter.convertToResponseDto(product)).thenReturn(responseDTO);

        ProductResponseDTO result = productService.addProduct(requestDTO);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void testGetProductById_Success() {
        Product product = new Product();
        product.setId(1L);
        ProductResponseDTO responseDTO = new ProductResponseDTO();
        responseDTO.setId(1L);

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productConverter.convertToResponseDto(product)).thenReturn(responseDTO);

        ProductResponseDTO result = productService.getProductById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void testGetAllProducts() {
        Product product = new Product();
        ProductResponseDTO responseDTO = new ProductResponseDTO();

        when(productRepository.findAll()).thenReturn(Collections.singletonList(product));
        when(productConverter.convertToResponseDto(product)).thenReturn(responseDTO);

        List<ProductResponseDTO> result = productService.getAllProducts();

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testSearchProductByKeyword() {
        Product product = new Product();
        product.setId(1L);
        ProductResponseDTO responseDTO = new ProductResponseDTO();
        responseDTO.setId(1L);

        when(productRepository.findByProductNameContainingIgnoreCase("test"))
                .thenReturn(Collections.singletonList(product));
        when(modelMapper.map(product, ProductResponseDTO.class)).thenReturn(responseDTO);

        List<ProductResponseDTO> result = productService.searchProductByKeyword("test");

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testAddProduct_ProductNameExists() {
        ProductRequestDTO requestDTO = new ProductRequestDTO();
        requestDTO.setProductName("Existing Product");

        when(productRepository.existsByProductName("Existing Product")).thenReturn(true);

        assertThrows(ResourceAlreadyExistsException.class, () -> {
            productService.addProduct(requestDTO);
        });
    }

    @Test
    void testGetProductById_NotFound() {
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            productService.getProductById(1L);
        });
    }
}
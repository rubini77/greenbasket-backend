package com.hcl.ecommerce.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void testProductEntity() {
        Product product = new Product();
        product.setId(1L);
        product.setCategory(Category.FRUITS);
        product.setProductName("Test Product");
        product.setBrandName("Test Brand");
        product.setQuantity(10);
        product.setPrice(100.0);
        product.setDiscount(10.0);
        product.setSpecialPrice(90.0);
        product.setImage("test.jpg");

        assertEquals(1L, product.getId());
        assertEquals(Category.FRUITS, product.getCategory());
        assertEquals("Test Product", product.getProductName());
        assertEquals("Test Brand", product.getBrandName());
        assertEquals(10, product.getQuantity());
        assertEquals(100.0, product.getPrice());
        assertEquals(10.0, product.getDiscount());
        assertEquals(90.0, product.getSpecialPrice());
        assertEquals("test.jpg", product.getImage());
    }
}
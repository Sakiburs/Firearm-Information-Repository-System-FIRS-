package com.firs.project.service;

import com.firs.project.model.Product;
import com.firs.project.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void getAllProductsReturnsRepositoryResults() {
        Product product = new Product();
        product.setName("Sample Product");
        List<Product> products = List.of(product);
        when(productRepository.findAll()).thenReturn(products);

        List<Product> result = productService.getAllProducts();

        assertEquals(1, result.size());
        assertSame(product, result.get(0));
        verify(productRepository).findAll();
    }

    @Test
    void getAllProductsReturnsEmptyListWhenCatalogIsEmpty() {
        when(productRepository.findAll()).thenReturn(List.of());

        assertTrue(productService.getAllProducts().isEmpty());
    }
}

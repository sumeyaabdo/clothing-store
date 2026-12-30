package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Optional;
import static org.mockito.Mockito.verify;

class ProductServiceTest
{
    @Test
    public void search_shouldReturn_featuredAndNonFeaturedProducts()
    {
        // arrange
        ProductRepository productRepository = mock(ProductRepository.class);
        ProductService productService = new ProductService(productRepository);

        Product featuredProduct = new Product();
        featuredProduct.setProductId(1);
        featuredProduct.setFeatured(true);

        Product nonFeaturedProduct = new Product();
        nonFeaturedProduct.setProductId(2);
        nonFeaturedProduct.setFeatured(false);

        when(productRepository.findAll())
                .thenReturn(List.of(featuredProduct, nonFeaturedProduct));

        // act
        List<Product> actual = productService.search(null, null, null, null);

        // assert
        assertEquals(2, actual.size());
        assertEquals(List.of(featuredProduct, nonFeaturedProduct), actual);
    }

    @Test
    public void update_shouldSave_theCorrectStock()
    {
        // arrange
        ProductRepository productRepository = mock(ProductRepository.class);
        ProductService productService = new ProductService(productRepository);

        Product existingProduct = new Product();
        existingProduct.setProductId(1);
        existingProduct.setStock(25);

        Product updatedProduct = new Product();
        updatedProduct.setProductId(1);
        updatedProduct.setStock(50);

        when(productRepository.findById(1))
                .thenReturn(Optional.of(existingProduct));

        when(productRepository.save(existingProduct))
                .thenReturn(existingProduct);

        // act
        Product actual = productService.update(1, updatedProduct);

        // assert
        assertEquals(50, actual.getStock());
        verify(productRepository).save(existingProduct);
    }
}

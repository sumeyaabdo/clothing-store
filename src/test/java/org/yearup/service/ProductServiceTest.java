package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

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
}

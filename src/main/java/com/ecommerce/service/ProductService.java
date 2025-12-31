package com.ecommerce.service;

import com.ecommerce.exception.ProductException;
import com.ecommerce.model.Product;
import com.ecommerce.model.Seller;
import com.ecommerce.request.CreateProductRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
    Product createProduct(CreateProductRequest req, Seller seller) throws IllegalAccessException;

    void deleteProduct(Long id) throws ProductException;

    Product updateProduct(Long id, Product product) throws ProductException;

    Product findProductById(Long id) throws ProductException;

    List<Product> searchProducts(String query);

    Page<Product> getAllProducts(
            String category,
            String brand,
            String colors,
            String sizes,
            Integer minPrice,
            Integer maxPrice,
            String minDiscount,
            String sort,
            String stock,
            String pageNumber
    );

    List<Product> getProductsBySellerId(Long sellerId);
}

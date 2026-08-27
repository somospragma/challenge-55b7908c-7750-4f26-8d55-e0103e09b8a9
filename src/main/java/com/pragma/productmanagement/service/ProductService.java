package com.pragma.productmanagement.service;

import com.pragma.productmanagement.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductService {

    Optional<Product> addProduct(Product product);
    Optional<Product> updateProduct(String name, Product product);
    boolean deleteProduct(String name);
    List<Product> getAllProducts();
}
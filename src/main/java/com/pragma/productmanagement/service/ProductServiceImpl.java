package com.pragma.productmanagement.service;

import com.pragma.productmanagement.model.Product;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    private final List<Product> products = new ArrayList<>();

    @Override
    public Optional<Product> addProduct(Product product) {
        if (products.stream().anyMatch(p -> p.getName().equals(product.getName()))) {
            return Optional.empty();
        }
        products.add(product);
        return Optional.of(product);
    }

    @Override
    public Optional<Product> updateProduct(String name, Product product) {
        Optional<Product> existingProduct = products.stream().filter(p -> p.getName().equals(name)).findFirst();
        if (existingProduct.isPresent()) {
            products.remove(existingProduct.get());
            products.add(product);
            return Optional.of(product);
        }
        return Optional.empty();
    }

    @Override
    public boolean deleteProduct(String name) {
        return products.removeIf(p -> p.getName().equals(name));
    }

    @Override
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }
}
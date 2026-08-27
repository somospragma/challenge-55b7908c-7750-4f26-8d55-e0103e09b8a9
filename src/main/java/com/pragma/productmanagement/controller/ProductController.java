package com.pragma.productmanagement.controller;

import com.pragma.productmanagement.model.Product;
import com.pragma.productmanagement.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        return productService.addProduct(product)
               .map(p -> ResponseEntity.ok(p))
               .orElseGet(() -> ResponseEntity.badRequest().build());
    }

    @PutMapping("/{name}")
    public ResponseEntity<Product> updateProduct(@PathVariable String name, @RequestBody Product product) {
        return productService.updateProduct(name, product)
               .map(p -> ResponseEntity.ok(p))
               .orElseGet(() -> ResponseEntity.badRequest().build());
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String name) {
        if (productService.deleteProduct(name)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }
}
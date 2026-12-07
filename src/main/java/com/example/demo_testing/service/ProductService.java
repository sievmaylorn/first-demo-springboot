
package com.example.demo_testing.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo_testing.entity.Product;


@Service
public class ProductService {

    private List<Product> products = new ArrayList<>();

    public ProductService() {
        this.products = new ArrayList<>();

        products.add(new Product(1L, "Product 1", 10.0));
        products.add(new Product(2L, "Product 2", 20.0));   
        products.add(new Product(3L, "Product 3", 30.0));
    }

    // Get all products
    public List<Product> getAllProducts(){
        return products;
    }

    // Get product by ID
    public Product getProductById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}

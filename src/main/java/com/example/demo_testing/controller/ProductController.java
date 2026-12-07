package com.example.demo_testing.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo_testing.entity.Product;
import com.example.demo_testing.service.ProductService;


@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // get all products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Get by ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Add product
    @GetMapping("/add")
    public Product addProduct(Product product) {
        return productService.addProduct(product);
    }

    // Update product
    @GetMapping("/update/{id}")
    public Product updateProduct(@PathVariable Long id, Product updatedProduct) {
        return productService.updateProductById(id, updatedProduct);
    }

    // Delete product
    @GetMapping("/delete/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }


}
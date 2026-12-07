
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

    public Product addProduct(Product product) {
        long newId = products.stream()
                .mapToLong(Product::getId)
                .max()
                .orElse(0) + 1;

        product.setId(newId);
        products.add(product);

        return product;
    }

    // Update product
    public Product updateProduct(Long id, Product updatedProduct) {
        Product existingProduct = getProductById(id);
        if (existingProduct != null) {
            existingProduct.setName(updatedProduct.getName());
            existingProduct.setPrice(updatedProduct.getPrice());
        }
        return existingProduct;
    }

    // Delete product
    public boolean deleteProduct(Long id) {
        Product productToDelete = getProductById(id);
        if (productToDelete != null) {
            products.remove(productToDelete);
            return true;
        }
        return false;
    }

    // Update by ID
    public Product updateProductById(Long id, Product updatedProduct) {
        Product existingProduct = getProductById(id);
        if (existingProduct != null) {
            existingProduct.setName(updatedProduct.getName());
            existingProduct.setPrice(updatedProduct.getPrice());
            return existingProduct;
        }
        return null;
    }


}

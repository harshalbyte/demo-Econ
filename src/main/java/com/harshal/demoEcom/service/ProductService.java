package com.harshal.demoEcom.service;
import com.harshal.demoEcom.dto.ProductRequest;
import com.harshal.demoEcom.model.Product;
import com.harshal.demoEcom.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product addProduct(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        return productRepository.save(product);
    }

    public Product updateStock(Long id, int change) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));

        int updatedStock = product.getStockQuantity() + change;
        if (updatedStock < 0) {
            throw new RuntimeException("Stock cannot go below zero!");
        }

        product.setStockQuantity(updatedStock);
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with ID: " + id);
        }
        productRepository.deleteById(id);
    }
}
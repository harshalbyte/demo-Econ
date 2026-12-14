package com.harshal.demoEcom.controller;
import com.harshal.demoEcom.dto.ProductRequest;
import com.harshal.demoEcom.model.Product;
import com.harshal.demoEcom.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // Accessible by both ROLE_USER and ROLE_ADMIN
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Admin only: Add new product
    @PostMapping
    public Product addProduct(@Valid @RequestBody ProductRequest request) {
        return productService.addProduct(request);
    }

    // Admin only: Add or subtract stock (e.g., PATCH /api/products/1/stock?change=5 or ?change=-2)
    @PatchMapping("/{id}/stock")
    public Product updateStock(@PathVariable Long id, @RequestParam int change) {
        return productService.updateStock(id, change);
    }

    // Admin only: Delete product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }
}

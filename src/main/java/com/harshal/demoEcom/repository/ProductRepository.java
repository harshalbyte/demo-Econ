package com.harshal.demoEcom.repository;
import com.harshal.demoEcom.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

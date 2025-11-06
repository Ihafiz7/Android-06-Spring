package com.example.RestForAndroid.repo;


import com.example.RestForAndroid.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Find by SKU
    Optional<Product> findBySku(String sku);

    // Find by category
    List<Product> findByCategory(String category);

    // FIX: Changed from BigDecimal to Double
    List<Product> findByPriceLessThan(Double price);

    // Find products with quantity greater than
    List<Product> findByQuantityGreaterThan(Integer quantity);

    // Find products by manufacturing date range
    List<Product> findByManufacturingDateBetween(LocalDate startDate, LocalDate endDate);

    // Check if SKU exists
    boolean existsBySku(String sku);

    // Find by name containing (search)
    List<Product> findByNameContainingIgnoreCase(String name);
}
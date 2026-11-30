package com.abhishek.productmanagement.repository;

import com.abhishek.productmanagement.entity.Product;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByPriceGreaterThanEqual(BigDecimal minPrice);
    List<Product> findByCategoryIgnoreCase(String category);

    // Pageable supplies the requested N limit while sorting by quantity descending.
    List<Product> findByOrderByQuantityDesc(Pageable pageable);
}

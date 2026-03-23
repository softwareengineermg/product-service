package com.merckb2bordering.product.repository;

import com.merckb2bordering.product.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByActiveTrue();

    @Query("SELECT p\n" +
            "FROM products p\n" +
            "WHERE p.active = true\n" +
            "  AND p.stockQuantity > 0\n" +
            "  AND LOWER(p.name) LIKE CONCAT('%', CONCAT(LOWER(:keyword), '%'))")
    List<Product> searchProducts(String keyword);

    Optional<Product> findByIdAndActiveTrue(Long id);
}

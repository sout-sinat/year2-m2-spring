package kh.edu.istad.b02m2restapi.repository;

import kh.edu.istad.b02m2restapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    @Query("""
SELECT p
FROM Product p
WHERE p.isAvailable = ?1 AND p.quantity > ?2
"""
    )
    List<Product>findAvailableProduct(Boolean isAvailable,Integer quantity);
}

package io.ordermanagement.modules.product.repository;

import io.ordermanagement.modules.product.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    Page<Product> findByProductNameContainingIgnoreCase(String productName, Pageable pageable);
    
    @Query("SELECT p FROM Product p WHERE p.stockQuantity <= p.lowStockThreshold")
    List<Product> findLowStockProducts();
    
    @Query("SELECT p FROM Product p WHERE p.productPrice BETWEEN :minPrice AND :maxPrice")
    Page<Product> findByProductPriceBetween(@Param("minPrice") Double minPrice, 
                                           @Param("maxPrice") Double maxPrice, Pageable pageable);
}
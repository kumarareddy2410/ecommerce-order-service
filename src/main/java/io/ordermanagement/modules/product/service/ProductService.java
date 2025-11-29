package io.ordermanagement.modules.product.service;

import io.ordermanagement.common.base.BaseService;
import io.ordermanagement.modules.product.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ProductService extends BaseService<Product, Long> {
    
    Product findProductById(Long productId);
    
    Page<Product> searchProductsByName(String productName, Pageable pageable);
    
    List<Product> getLowStockProducts();
    
    Product updateProductStock(Long productId, Integer quantity);
    
    boolean reserveProductStock(Long productId, Integer quantity);
    
    void restoreProductStock(Long productId, Integer quantity);
    
    Page<Product> getProductsByPriceRange(Double minPrice, Double maxPrice, Pageable pageable);
}
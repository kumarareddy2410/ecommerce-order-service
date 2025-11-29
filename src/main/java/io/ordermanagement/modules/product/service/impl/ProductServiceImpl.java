package io.ordermanagement.modules.product.service.impl;

import io.ordermanagement.common.exceptions.ResourceNotFoundException;
import io.ordermanagement.modules.product.entity.Product;
import io.ordermanagement.modules.product.repository.ProductRepository;
import io.ordermanagement.modules.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    @Override
    public Product create(Product product) {
        return productRepository.save(product);
    }
    
    @Override
    public Page<Product> findAll(Pageable pageable) {
        return productRepository.findAll(pageable);
    }
    
    @Override
    public Optional<Product> findById(Long productId) {
        return productRepository.findById(productId);
    }
    
    @Override
    public Product findProductById(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));
    }
    
    @Override
    public Product update(Long productId, Product productDetails) {
        Product existingProduct = findProductById(productId);
        existingProduct.setProductName(productDetails.getProductName());
        existingProduct.setProductDescription(productDetails.getProductDescription());
        existingProduct.setProductPrice(productDetails.getProductPrice());
        existingProduct.setStockQuantity(productDetails.getStockQuantity());
        return productRepository.save(existingProduct);
    }
    
    @Override
    public void deleteById(Long productId) {
        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Product", "productId", productId);
        }
        productRepository.deleteById(productId);
    }
    
    @Override
    public Page<Product> searchProductsByName(String productName, Pageable pageable) {
        return productRepository.findByProductNameContainingIgnoreCase(productName, pageable);
    }
    
    @Override
    public List<Product> getLowStockProducts() {
        return productRepository.findLowStockProducts();
    }
    
    @Override
    public Product updateProductStock(Long productId, Integer quantity) {
        Product existingProduct = findProductById(productId);
        existingProduct.setStockQuantity(existingProduct.getStockQuantity() + quantity);
        return productRepository.save(existingProduct);
    }
    
    @Override
    public boolean reserveProductStock(Long productId, Integer quantity) {
        Product existingProduct = findProductById(productId);
        if (existingProduct.getStockQuantity() >= quantity) {
            existingProduct.setStockQuantity(existingProduct.getStockQuantity() - quantity);
            productRepository.save(existingProduct);
            return true;
        }
        return false;
    }
    
    @Override
    public void restoreProductStock(Long productId, Integer quantity) {
        Product existingProduct = findProductById(productId);
        existingProduct.setStockQuantity(existingProduct.getStockQuantity() + quantity);
        productRepository.save(existingProduct);
    }
    
    @Override
    public Page<Product> getProductsByPriceRange(Double minPrice, Double maxPrice, Pageable pageable) {
        return productRepository.findByProductPriceBetween(minPrice, maxPrice, pageable);
    }
}
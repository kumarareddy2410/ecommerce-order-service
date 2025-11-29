package io.ordermanagement.modules.order.repository;

import io.ordermanagement.common.enums.OrderStatus;
import io.ordermanagement.modules.order.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    Page<Order> findByOrderStatus(OrderStatus orderStatus, Pageable pageable);
    
    @Query("SELECT o FROM Order o WHERE o.productName LIKE %:productName%")
    Page<Order> findByProductNameContaining(@Param("productName") String productName, Pageable pageable);
    
    Page<Order> findByOrderQuantityGreaterThan(Integer orderQuantity, Pageable pageable);
    
    Page<Order> findByCustomerCustomerId(Long customerId, Pageable pageable);
    
    @Query("SELECT o FROM Order o WHERE o.orderDate BETWEEN :startDate AND :endDate")
    Page<Order> findByOrderDateBetween(@Param("startDate") LocalDateTime startDate, 
                                      @Param("endDate") LocalDateTime endDate, Pageable pageable);
    
    @Query("SELECT o FROM Order o WHERE o.unitPrice BETWEEN :minPrice AND :maxPrice")
    Page<Order> findByUnitPriceBetween(@Param("minPrice") Double minPrice, 
                                      @Param("maxPrice") Double maxPrice, Pageable pageable);
    
    @Query("SELECT COALESCE(SUM(o.orderQuantity * o.unitPrice), 0) FROM Order o WHERE o.orderStatus = 'DELIVERED'")
    Double calculateTotalRevenue();
    
    @Query("SELECT COUNT(o) FROM Order o WHERE o.orderStatus = :orderStatus")
    Long countByOrderStatus(@Param("orderStatus") OrderStatus orderStatus);
    
    @Query("SELECT COALESCE(AVG(o.orderQuantity * o.unitPrice), 0) FROM Order o WHERE o.orderStatus = 'DELIVERED'")
    Double calculateAverageOrderValue();
    
    @Query("SELECT o.productName, SUM(o.orderQuantity) as totalQuantitySold FROM Order o WHERE o.orderStatus = 'DELIVERED' GROUP BY o.productName ORDER BY totalQuantitySold DESC")
    List<Object[]> findTopSellingProducts();
    
    @Query("SELECT o FROM Order o WHERE o.expiryDate < CURRENT_TIMESTAMP AND o.orderStatus = 'PENDING'")
    List<Order> findExpiredOrders();
    
    @Query("SELECT DATE(o.orderDate), SUM(o.orderQuantity * o.unitPrice) FROM Order o WHERE o.orderStatus = 'DELIVERED' AND o.orderDate >= :fromDate GROUP BY DATE(o.orderDate)")
    List<Object[]> findDailySalesData(@Param("fromDate") LocalDateTime fromDate);
}
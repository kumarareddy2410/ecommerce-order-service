package io.ordermanagement.modules.analytics.service.impl;

import io.ordermanagement.common.enums.OrderStatus;
import io.ordermanagement.modules.analytics.service.AnalyticsService;
import io.ordermanagement.modules.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class AnalyticsServiceImpl implements AnalyticsService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Override
    @Cacheable("orderStatistics")
    public Map<String, Object> getOrderStatistics() {
        Map<String, Object> statisticsMap = new HashMap<>();
        statisticsMap.put("totalRevenue", getTotalRevenue());
        statisticsMap.put("averageOrderValue", getAverageOrderValue());
        statisticsMap.put("totalOrdersCount", getTotalOrdersCount());
        statisticsMap.put("pendingOrdersCount", orderRepository.countByOrderStatus(OrderStatus.PENDING));
        statisticsMap.put("confirmedOrdersCount", orderRepository.countByOrderStatus(OrderStatus.CONFIRMED));
        statisticsMap.put("shippedOrdersCount", orderRepository.countByOrderStatus(OrderStatus.SHIPPED));
        statisticsMap.put("deliveredOrdersCount", orderRepository.countByOrderStatus(OrderStatus.DELIVERED));
        statisticsMap.put("cancelledOrdersCount", orderRepository.countByOrderStatus(OrderStatus.CANCELLED));
        return statisticsMap;
    }
    
    @Override
    @Cacheable("topSellingProducts")
    public List<Object[]> getTopSellingProducts() {
        return orderRepository.findTopSellingProducts();
    }
    
    @Override
    public List<Object[]> getDailySalesReport(int numberOfDays) {
        LocalDateTime fromDate = LocalDateTime.now().minusDays(numberOfDays);
        return orderRepository.findDailySalesData(fromDate);
    }
    
    @Override
    public Map<String, Long> getOrderStatusDistribution() {
        Map<String, Long> statusDistributionMap = new HashMap<>();
        for (OrderStatus orderStatus : OrderStatus.values()) {
            statusDistributionMap.put(orderStatus.name(), orderRepository.countByOrderStatus(orderStatus));
        }
        return statusDistributionMap;
    }
    
    @Override
    public Double getTotalRevenue() {
        return orderRepository.calculateTotalRevenue();
    }
    
    @Override
    public Double getAverageOrderValue() {
        return orderRepository.calculateAverageOrderValue();
    }
    
    @Override
    public Long getTotalOrdersCount() {
        return orderRepository.count();
    }
}
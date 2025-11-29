package io.ordermanagement.modules.analytics.service;

import java.util.List;
import java.util.Map;

public interface AnalyticsService {
    
    Map<String, Object> getOrderStatistics();
    
    List<Object[]> getTopSellingProducts();
    
    List<Object[]> getDailySalesReport(int numberOfDays);
    
    Map<String, Long> getOrderStatusDistribution();
    
    Double getTotalRevenue();
    
    Double getAverageOrderValue();
    
    Long getTotalOrdersCount();
}
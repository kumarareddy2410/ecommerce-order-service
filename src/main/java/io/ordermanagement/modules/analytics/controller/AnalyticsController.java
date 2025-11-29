package io.ordermanagement.modules.analytics.controller;

import io.ordermanagement.common.constants.ApiConstants;
import io.ordermanagement.modules.analytics.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(ApiConstants.ANALYTICS_PATH)
@CrossOrigin(origins = "*")
public class AnalyticsController {
    
    @Autowired
    private AnalyticsService analyticsService;
    
    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getOrderStatistics() {
        Map<String, Object> orderStatistics = analyticsService.getOrderStatistics();
        return ResponseEntity.ok(orderStatistics);
    }
    
    @GetMapping("/top-selling-products")
    public ResponseEntity<List<Object[]>> getTopSellingProducts() {
        List<Object[]> topSellingProducts = analyticsService.getTopSellingProducts();
        return ResponseEntity.ok(topSellingProducts);
    }
    
    @GetMapping("/daily-sales-report")
    public ResponseEntity<List<Object[]>> getDailySalesReport(
            @RequestParam(defaultValue = "30") int numberOfDays) {
        List<Object[]> dailySalesReport = analyticsService.getDailySalesReport(numberOfDays);
        return ResponseEntity.ok(dailySalesReport);
    }
    
    @GetMapping("/order-status-distribution")
    public ResponseEntity<Map<String, Long>> getOrderStatusDistribution() {
        Map<String, Long> statusDistribution = analyticsService.getOrderStatusDistribution();
        return ResponseEntity.ok(statusDistribution);
    }
}
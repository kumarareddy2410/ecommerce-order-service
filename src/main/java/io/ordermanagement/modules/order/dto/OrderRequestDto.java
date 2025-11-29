package io.ordermanagement.modules.order.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class OrderRequestDto {
    
    @NotBlank(message = "Product name is required")
    private String productName;
    
    @Min(value = 1, message = "Order quantity must be at least 1")
    private Integer orderQuantity;
    
    @DecimalMin(value = "0.01", message = "Unit price must be positive")
    private Double unitPrice;
    
    private Long customerId;
    private Long productId;
    
    public OrderRequestDto() {}
    
    public OrderRequestDto(String productName, Integer orderQuantity, Double unitPrice) {
        this.productName = productName;
        this.orderQuantity = orderQuantity;
        this.unitPrice = unitPrice;
    }
    
    // Getters and Setters with proper naming
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    
    public Integer getOrderQuantity() { return orderQuantity; }
    public void setOrderQuantity(Integer orderQuantity) { this.orderQuantity = orderQuantity; }
    
    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }
    
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
}
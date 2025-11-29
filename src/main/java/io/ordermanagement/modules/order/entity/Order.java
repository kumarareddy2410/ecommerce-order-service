package io.ordermanagement.modules.order.entity;

import io.ordermanagement.common.enums.OrderStatus;
import io.ordermanagement.modules.customer.entity.Customer;
import io.ordermanagement.modules.product.entity.Product;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    
    @NotBlank(message = "Product name is required")
    @Column(name = "product_name", nullable = false)
    private String productName;
    
    @Min(value = 1, message = "Order quantity must be at least 1")
    @Column(name = "order_quantity", nullable = false)
    private Integer orderQuantity;
    
    @DecimalMin(value = "0.01", message = "Unit price must be positive")
    @Column(name = "unit_price", nullable = false)
    private Double unitPrice;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "order_status", nullable = false)
    private OrderStatus orderStatus = OrderStatus.PENDING;
    
    @Column(name = "order_date", nullable = false, updatable = false)
    private LocalDateTime orderDate = LocalDateTime.now();
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();
    
    @Column(name = "expiry_date")
    private LocalDateTime expiryDate;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;
    
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    public Order() {
        this.expiryDate = LocalDateTime.now().plusDays(30);
    }
    
    public Order(String productName, Integer orderQuantity, Double unitPrice) {
        this();
        this.productName = productName;
        this.orderQuantity = orderQuantity;
        this.unitPrice = unitPrice;
    }
    
    // Getters and Setters with proper naming
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    
    public Integer getOrderQuantity() { return orderQuantity; }
    public void setOrderQuantity(Integer orderQuantity) { this.orderQuantity = orderQuantity; }
    
    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }
    
    public OrderStatus getOrderStatus() { return orderStatus; }
    public void setOrderStatus(OrderStatus orderStatus) { this.orderStatus = orderStatus; }
    
    public LocalDateTime getOrderDate() { return orderDate; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    
    public LocalDateTime getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDateTime expiryDate) { this.expiryDate = expiryDate; }
    
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    
    public Double getTotalAmount() { return orderQuantity * unitPrice; }
    public boolean isExpired() { return LocalDateTime.now().isAfter(expiryDate); }
}
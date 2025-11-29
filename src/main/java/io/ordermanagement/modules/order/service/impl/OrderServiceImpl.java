package io.ordermanagement.modules.order.service.impl;

import io.ordermanagement.common.enums.OrderStatus;
import io.ordermanagement.common.exceptions.BusinessException;
import io.ordermanagement.common.exceptions.ResourceNotFoundException;
import io.ordermanagement.modules.customer.service.CustomerService;
import io.ordermanagement.modules.order.dto.OrderRequestDto;
import io.ordermanagement.modules.order.dto.OrderResponseDto;
import io.ordermanagement.modules.order.entity.Order;
import io.ordermanagement.modules.order.mapper.OrderMapper;
import io.ordermanagement.modules.order.repository.OrderRepository;
import io.ordermanagement.modules.order.service.OrderService;
import io.ordermanagement.modules.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private ProductService productService;
    
    @Autowired
    private CustomerService customerService;
    
    @Autowired
    private OrderMapper orderMapper;
    
    @Override
    public OrderResponseDto createOrder(OrderRequestDto orderRequestDto) {
        Order order = orderMapper.toEntity(orderRequestDto);
        
        if (orderRequestDto.getCustomerId() != null) {
            order.setCustomer(customerService.findCustomerById(orderRequestDto.getCustomerId()));
        }
        
        if (orderRequestDto.getProductId() != null) {
            order.setProduct(productService.findProductById(orderRequestDto.getProductId()));
            if (!productService.reserveProductStock(orderRequestDto.getProductId(), orderRequestDto.getOrderQuantity())) {
                throw new BusinessException("Insufficient stock for product");
            }
        }
        
        Order savedOrder = orderRepository.save(order);
        
        if (order.getCustomer() != null) {
            int loyaltyPointsToAdd = (int) (order.getTotalAmount() / 10);
            customerService.addLoyaltyPoints(order.getCustomer().getCustomerId(), loyaltyPointsToAdd);
        }
        
        return orderMapper.toResponseDto(savedOrder);
    }
    
    @Override
    public Page<OrderResponseDto> getAllOrdersDto(Pageable pageable) {
        return orderRepository.findAll(pageable).map(orderMapper::toResponseDto);
    }
    
    @Override
    public OrderResponseDto getOrderDtoById(Long orderId) {
        return orderRepository.findById(orderId)
                .map(orderMapper::toResponseDto)
                .orElse(null);
    }
    
    @Override
    public OrderResponseDto updateOrder(Long orderId, OrderRequestDto orderRequestDto) {
        Order existingOrder = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "orderId", orderId));
        
        orderMapper.updateEntityFromDto(orderRequestDto, existingOrder);
        Order updatedOrder = orderRepository.save(existingOrder);
        return orderMapper.toResponseDto(updatedOrder);
    }
    
    @Override
    public OrderResponseDto updateOrderStatus(Long orderId, OrderStatus orderStatus) {
        Order existingOrder = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "orderId", orderId));
        
        OrderStatus currentStatus = existingOrder.getOrderStatus();
        if (!isValidStatusTransition(currentStatus, orderStatus)) {
            throw new BusinessException("Invalid status transition from " + currentStatus + " to " + orderStatus);
        }
        
        existingOrder.setOrderStatus(orderStatus);
        Order updatedOrder = orderRepository.save(existingOrder);
        return orderMapper.toResponseDto(updatedOrder);
    }
    
    @Override
    public Page<OrderResponseDto> getOrdersByStatus(OrderStatus orderStatus, Pageable pageable) {
        return orderRepository.findByOrderStatus(orderStatus, pageable).map(orderMapper::toResponseDto);
    }
    
    @Override
    public Page<OrderResponseDto> searchOrdersByProductName(String productName, Pageable pageable) {
        return orderRepository.findByProductNameContaining(productName, pageable)
                .map(orderMapper::toResponseDto);
    }
    
    @Override
    public OrderResponseDto increaseOrderQuantity(Long orderId, Integer quantity) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "orderId", orderId));
        order.setOrderQuantity(order.getOrderQuantity() + quantity);
        Order savedOrder = orderRepository.save(order);
        return orderMapper.toResponseDto(savedOrder);
    }
    
    @Override
    public OrderResponseDto decreaseOrderQuantity(Long orderId, Integer quantity) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "orderId", orderId));
        order.setOrderQuantity(Math.max(0, order.getOrderQuantity() - quantity));
        Order savedOrder = orderRepository.save(order);
        return orderMapper.toResponseDto(savedOrder);
    }
    
    // Base Service Implementation
    @Override
    public Order create(Order entity) {
        return orderRepository.save(entity);
    }
    
    @Override
    public Page<Order> findAll(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }
    
    @Override
    public Optional<Order> findById(Long id) {
        return orderRepository.findById(id);
    }
    
    @Override
    public Order update(Long id, Order entity) {
        entity.setOrderId(id);
        return orderRepository.save(entity);
    }
    
    @Override
    public void deleteById(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new ResourceNotFoundException("Order", "orderId", id);
        }
        orderRepository.deleteById(id);
    }
    
    private boolean isValidStatusTransition(OrderStatus fromStatus, OrderStatus toStatus) {
        return switch (fromStatus) {
            case PENDING -> toStatus == OrderStatus.CONFIRMED || toStatus == OrderStatus.CANCELLED;
            case CONFIRMED -> toStatus == OrderStatus.SHIPPED || toStatus == OrderStatus.CANCELLED;
            case SHIPPED -> toStatus == OrderStatus.DELIVERED;
            case DELIVERED, CANCELLED -> false;
        };
    }
}
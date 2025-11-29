package io.ordermanagement.modules.order.service;

import io.ordermanagement.common.base.BaseService;
import io.ordermanagement.common.enums.OrderStatus;
import io.ordermanagement.modules.order.dto.OrderRequestDto;
import io.ordermanagement.modules.order.dto.OrderResponseDto;
import io.ordermanagement.modules.order.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService extends BaseService<Order, Long> {
    
    OrderResponseDto createOrder(OrderRequestDto orderRequestDto);
    
    Page<OrderResponseDto> getAllOrdersDto(Pageable pageable);
    
    OrderResponseDto getOrderDtoById(Long orderId);
    
    OrderResponseDto updateOrder(Long orderId, OrderRequestDto orderRequestDto);
    
    OrderResponseDto updateOrderStatus(Long orderId, OrderStatus orderStatus);
    
    Page<OrderResponseDto> getOrdersByStatus(OrderStatus orderStatus, Pageable pageable);
    
    Page<OrderResponseDto> searchOrdersByProductName(String productName, Pageable pageable);
    
    OrderResponseDto increaseOrderQuantity(Long orderId, Integer quantity);
    
    OrderResponseDto decreaseOrderQuantity(Long orderId, Integer quantity);
}